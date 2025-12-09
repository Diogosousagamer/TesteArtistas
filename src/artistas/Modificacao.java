package artistas;

import java.io.IOException;
import controller.ModificacaoController;
import controller.PrincipalController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Modificacao extends Application {
	PrincipalController p;
	long id;
	String nome;
	
	public Modificacao(PrincipalController p, long id, String nome) {
		this.p = p;
		this.id = id;
		this.nome = nome;
	}
	
	@Override
	public void start(Stage stage) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/TelaModificacao.fxml"));
			Parent root = loader.load();
			Scene scene = new Scene(root);
			ModificacaoController m = loader.getController();
			m.setPrincipal(p);
			m.setId(id);
			m.setNome(nome);
			
			stage.setTitle("Modificar artista");
			stage.setScene(scene);
			stage.setResizable(false);
			stage.show();
			
			m.setStage(stage);
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
