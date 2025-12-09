package controller;

import java.net.URL;
import java.util.ResourceBundle;
import dao.ArtistaDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.Artista;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class CadastroController implements Initializable {
	@FXML
	private TextField txtNome;
	
	@FXML
	private Button btnConfirmar;
	
	private ArtistaDAO bdArtistas;
	
	private PrincipalController p;
	
	private Stage stage;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		bdArtistas = new ArtistaDAO();
	}
	
	@FXML
	private void confirmarCadastro(ActionEvent event) {
		if (!txtNome.getText().isEmpty()) {
			String nome = txtNome.getText();
			
			if (bdArtistas.cadastrarArtista(new Artista(nome))) {
				fechar();
				p.atualizarTabela();
				Alert alert = new Alert(AlertType.CONFIRMATION);
				alert.setHeaderText("Artista cadastrado com sucesso!");
				alert.show();
			}
			else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setHeaderText("Falha no cadastro!");
				alert.show();
			}
		}
		else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setHeaderText("Informe o nome do artista para prosseguir com o cadastro");
			alert.show();
		}
	}
	
	public void setPrincipal(PrincipalController p) {
		this.p = p;
	}
	
	private void fechar() {
		bdArtistas.fecharConexao();
		Stage stage = (Stage) btnConfirmar.getScene().getWindow();
		stage.close();
	}
	
	public void setStage(Stage stage) {
		this.stage = stage;
		
		stage.setOnCloseRequest(event -> {
			bdArtistas.fecharConexao();
		});
	}
}
