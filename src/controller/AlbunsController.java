package controller;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.HorizontalAlignment;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.ResourceBundle;
import artistas.NovoAlbum;
import dao.AlbumDAO;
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
import model.Album;
import model.Artista;

public class AlbunsController implements Initializable {
	@FXML
	private TableView<Album> tabelaAlbuns;
	
	@FXML
	private TableColumn<Album, String> clmTitulo;
	
	@FXML
	private TableColumn<Album, Date> clmLancamento;
	
	@FXML
	private TableColumn<Album, Integer> clmFaixas;
	
	@FXML
	private AnchorPane painelDados;
	
	@FXML
	private Label lblTitulo;
	
	@FXML
	private Label lblLancamento;
	
	@FXML
	private Label lblFaixas;
	
	@FXML
	private Button btnNovoAlbum;
	
	@FXML
	private Button btnPDF;
	
	private AlbumDAO bdAlbuns;
	
	private Artista artista;
	
	private Album selecao;
	
	private Stage stage;

	@Override
	public void initialize(URL url, ResourceBundle rb) {
		bdAlbuns = new AlbumDAO();
		
		tabelaAlbuns.getSelectionModel().selectedItemProperty().addListener(new ChangeListener() {
			@Override
			public void changed(ObservableValue observable, Object oldValue, Object newValue) {
				selecao = (Album) newValue;
				exibirDados();
			}
		});
	}
	
	public void iniciarTabela() {
		clmTitulo.setCellValueFactory(new PropertyValueFactory("titulo"));
		clmLancamento.setCellValueFactory(new PropertyValueFactory("lancamento"));
		clmFaixas.setCellValueFactory(new PropertyValueFactory("faixas"));
		atualizarTabela();
	}
	
	public void atualizarTabela() {
		tabelaAlbuns.setItems(obterItens());
	}
	
	public ObservableList<Album> obterItens() {
		return FXCollections.observableArrayList(bdAlbuns.visualizarAlbuns(artista));
	}
	
	@FXML
	private void cadastrarAlbum(ActionEvent event) {
		NovoAlbum novo = new NovoAlbum(this, artista);
		novo.start(new Stage());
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
				
				ArrayList<Album> albuns = bdAlbuns.visualizarAlbuns(artista);
				doc.add(new Paragraph("Álbuns de " + artista.getNome())
						.setTextAlignment(com.itextpdf.layout.properties.TextAlignment.CENTER)
						.setFontSize(25).setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD)));
				
				float[] colunas = {200F, 90F, 70F};
				Table tabela = new Table(colunas);
				tabela.setHorizontalAlignment(HorizontalAlignment.CENTER);
				
				Cell titulo = new Cell().add(new Paragraph("Título"))
						.setBackgroundColor(com.itextpdf.kernel.colors.ColorConstants.LIGHT_GRAY)
						.setTextAlignment(com.itextpdf.layout.properties.TextAlignment.CENTER)
						.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
				
				Cell lancamento = new Cell().add(new Paragraph("Lançamento"))
						.setBackgroundColor(com.itextpdf.kernel.colors.ColorConstants.LIGHT_GRAY)
						.setTextAlignment(com.itextpdf.layout.properties.TextAlignment.CENTER)
						.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
				
				Cell faixas = new Cell().add(new Paragraph("Nº Faixas"))
						.setBackgroundColor(com.itextpdf.kernel.colors.ColorConstants.LIGHT_GRAY)
						.setTextAlignment(com.itextpdf.layout.properties.TextAlignment.CENTER)
						.setFont(PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD));
				
				tabela.addHeaderCell(titulo);
				tabela.addHeaderCell(lancamento);
				tabela.addHeaderCell(faixas);
				
				for (int i = 0; i < albuns.size(); i++) {
					Album alb = albuns.get(i);
					
					String t = alb.getTitulo();
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					String dataLancamento = sdf.format(alb.getLancamento());
					String nFaixas = Integer.toString(alb.getFaixas());
					
					tabela.addCell(new Cell().add(new Paragraph(t)));
					tabela.addCell(new Cell().add(new Paragraph(dataLancamento)));
					tabela.addCell(new Cell().add(new Paragraph(nFaixas)));
				}
				
				doc.add(tabela);
				doc.close();
				
				Alert alert = new Alert(AlertType.CONFIRMATION);
				alert.setHeaderText("PDF gerado com sucesso!");
				alert.show();
			}
			else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setHeaderText("Geração de PDF interrompida!");
				alert.show();
			}
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public void setArtista(Artista artista) {
		this.artista = artista;
		iniciarTabela();
	}
	
	public void setStage(Stage stage) {
		this.stage = stage;
		
		stage.setOnCloseRequest(event -> {
			bdAlbuns.fecharConexao();
		});
	}
	
	private void exibirDados() {
		if (selecao != null) {
			lblTitulo.setText("Título: " + selecao.getTitulo());
			lblLancamento.setText("Lançamento: " + selecao.getLancamento());
			lblFaixas.setText("Nº Faixas: " + selecao.getFaixas());
			painelDados.setVisible(true);
		}
		else {
			lblTitulo.setText("Título: ");
			lblLancamento.setText("Lançamento: ");
			lblFaixas.setText("Nº Faixas: ");
			painelDados.setVisible(false);
		}
	}
}