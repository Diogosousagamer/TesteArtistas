package artistas;

import java.io.IOException;
import controller.CadastroController;
import controller.PrincipalController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Cadastro extends Application {
	PrincipalController p;
	
	public Cadastro(PrincipalController p) {
		this.p = p;
	}
	
	@Override
	public void start(Stage stage) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/TelaCadastro.fxml"));
			Parent root = loader.load();
			Scene scene = new Scene(root);
			CadastroController c = loader.getController();
			c.setPrincipal(p);
			
			stage.setTitle("Cadastrar artista");
			stage.setScene(scene);
			stage.setResizable(false);
			stage.show();
			
			c.setStage(stage);
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
