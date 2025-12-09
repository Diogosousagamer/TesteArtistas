package controller;

import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import artistas.Albuns;
import artistas.Cadastro;
import artistas.Modificacao;
import dao.ArtistaDAO;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import model.Artista;

public class PrincipalController implements Initializable {
	@FXML
	private AnchorPane painelDados;
	
	@FXML
	private Label lblId;
	
	@FXML
	private Label lblNome;
	
	@FXML
	private TableView<Artista> tabelaArtistas;
	
	@FXML
	private TableColumn<Artista, Long> clmId;
	
	@FXML
	private TableColumn<Artista, String> clmNome;
	
	@FXML
	private Button btnAlbuns;
	
	@FXML
	private Button btnRemover;
	
	@FXML
	private Button btnCadastrar;
	
	@FXML
	private Button btnModificar;
	
	@FXML
	private Button btnPDF;
	
	private ArtistaDAO bdArtistas;
	
	private Artista selecao;
	
	private Stage stage;
	
	@Override
	public void initialize(URL url, ResourceBundle rb) {
		bdArtistas = new ArtistaDAO();
		iniciarTabela();
		
		tabelaArtistas.getSelectionModel().selectedItemProperty().addListener(new ChangeListener() {
			@Override
			public void changed(ObservableValue observable, Object oldValue, Object newValue) {
				selecao = (Artista) newValue;
				exibirDados();
			}
		});
	}
	
	private void iniciarTabela() {
		clmId.setCellValueFactory(new PropertyValueFactory("id"));
		clmNome.setCellValueFactory(new PropertyValueFactory("nome"));
		atualizarTabela();
	}
	
	public ObservableList<Artista> mostrarItens() {
		return FXCollections.observableArrayList(bdArtistas.obterArtistas());
	}
	
	private void exibirDados() {
		if (selecao != null) {
			lblId.setText("Id: " + selecao.getId());
			lblNome.setText("Nome: " + selecao.getNome());
			painelDados.setVisible(true);
		}
		else {
			lblId.setText("Id: ");
			lblNome.setText("Nome: ");
			painelDados.setVisible(false);
		}
	}
	
	@FXML
	private void exibirAlbuns(ActionEvent event) {
		if (selecao != null) {
			Albuns albuns = new Albuns(selecao);
			albuns.start(new Stage());
		}
	}
	
	@FXML
	private void cadastrar(ActionEvent event) {
		Cadastro cadastro = new Cadastro(this);
		cadastro.start(new Stage());
	}
	
	@FXML
	private void remover(ActionEvent event) {
		if (selecao != null) {
			if (bdArtistas.removerArtista(selecao)) {
				Alert alert = new Alert(AlertType.CONFIRMATION);
				alert.setHeaderText("Artista deletado com sucesso!");
				alert.show();
			}
			else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setHeaderText("Não foi possível remover o artista!");
				alert.show();
			}
			
			atualizarTabela();
		}
		else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setHeaderText("Selecione um artista para ser removido!");
			alert.show();
		}
	}
	
	@FXML
	private void modificar(ActionEvent event) {
		if (selecao != null) {
			System.out.println(selecao.getId() + " " + selecao.getNome());
			long id = selecao.getId();
			String nome = selecao.getNome();
			Modificacao mod = new Modificacao(this, id, nome);
			mod.start(new Stage());
		}
		else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setHeaderText("Selecione um artista para que possa modificar!");
			alert.show();
		}
	}
	
	public void atualizarTabela() {
		tabelaArtistas.setItems(mostrarItens());
	}
	
	public void setStage(Stage stage) {
		this.stage = stage;
		
		stage.setOnCloseRequest(event -> {
			bdArtistas.fecharConexao();
		});
	}
	
	@FXML
	private void gerarPDF(ActionEvent event) {
		try {
			FileChooser fc = new FileChooser();
			fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF", "*.pdf"));
			File f = fc.showSaveDialog(new Stage());
			
			if (f != null) {
				PdfWriter writer = new PdfWriter(f.getAbsolutePath());
				PdfDocument pdf = new PdfDocument(writer);
				Document doc = new Document(pdf);
				
				ArrayList<Artista> artistas = bdArtistas.obterArtistas();
				float[] colunas = { 50F, 50F };
				Table tabela = new Table(colunas);
				
				Cell id = new Cell().add(new Paragraph("ID"))
						.setBackgroundColor(com.itextpdf.kernel.colors.ColorConstants.LIGHT_GRAY)
						.setTextAlignment(com.itextpdf.layout.properties.TextAlignment.CENTER);
				
				Cell nome = new Cell().add(new Paragraph("Nome"))
						.setBackgroundColor(com.itextpdf.kernel.colors.ColorConstants.LIGHT_GRAY)
						.setTextAlignment(com.itextpdf.layout.properties.TextAlignment.CENTER);
				
				tabela.addHeaderCell(id);
				tabela.addHeaderCell(nome);
				
				for (int i = 0; i < artistas.size(); i++) {
					Artista a = artistas.get(i);
					tabela.addCell(Long.toString(a.getId()));
					tabela.addCell(a.getNome());
				}
				
				doc.add(tabela);
				doc.close();
				
				Alert a = new Alert(AlertType.CONFIRMATION);
				a.setHeaderText("PDF gerado com sucesso!");
				a.show();
			}
			else {
				Alert a = new Alert(AlertType.ERROR);
				a.setHeaderText("Geração de PDF interrompida!");
				a.show();
			}
		} 
		catch (IOException e) {
			e.printStackTrace();
		}
	}
}