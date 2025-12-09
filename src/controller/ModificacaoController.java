package controller;

import java.net.URL;
import java.util.ResourceBundle;
import dao.ArtistaDAO;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.Artista;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

public class ModificacaoController implements Initializable {
	@FXML
	private Label lblId;
	
	@FXML
	private TextField txtNome;
	
	@FXML
	private Button btnConfirmar;
	
	private PrincipalController p;
	
	private ArtistaDAO bdArtistas;
	
	private Stage stage;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		bdArtistas = new ArtistaDAO();
	}
	
	@FXML
	private void confirmarModificacao() {
		if (!txtNome.getText().isEmpty()) {
			long novaId = Long.parseLong(lblId.getText());
			String novoNome = txtNome.getText();
			
			if (bdArtistas.modificarArtista(new Artista(novaId, novoNome))) {
				fechar();
				p.atualizarTabela();
				Alert alert = new Alert(AlertType.CONFIRMATION);
				alert.setHeaderText("Artista modificado com sucesso!");
				alert.show();
			}
			else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setHeaderText("Não foi possível prosseguir com a modificação!");
				alert.show();
			}
		}
		else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setHeaderText("Insira um novo nome para o artista para prosseguir com a modificação!");
			alert.show();
		}
	}
	
	private void fechar() {
		bdArtistas.fecharConexao();
		Stage stage = (Stage) btnConfirmar.getScene().getWindow();
		stage.close();
	}
	
	public void setPrincipal(PrincipalController p) {
		this.p = p;
	}
	
	public void setId(long id) {
		lblId.setText(Long.toString(id));
	}
	
	public void setNome(String nome) {
		txtNome.setText(nome);
	}
	
	public void setStage(Stage stage) {
		this.stage = stage;
		
		stage.setOnCloseRequest(event -> {
			bdArtistas.fecharConexao();
		});
	}
}