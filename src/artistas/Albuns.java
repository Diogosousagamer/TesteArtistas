package artistas;

import java.io.IOException;
import controller.AlbunsController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Artista;

public class Albuns extends Application {
	Artista a;
	
	public Albuns(Artista a) {
		this.a = a;
	}
	
	@Override
	public void start(Stage stage) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/TelaAlbuns.fxml"));
			Parent root = loader.load();
			Scene scene = new Scene(root);
			AlbunsController controller = loader.getController();
			controller.setArtista(a);
			
			stage.setTitle("Álbuns de " + a.getNome());
			stage.setScene(scene);
			stage.setResizable(false);
			stage.show();
			
			controller.setStage(stage);
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
