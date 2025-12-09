package artistas;

import java.io.IOException;

import controller.AlbunsController;
import controller.NovoAlbumController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Artista;

public class NovoAlbum extends Application {
	AlbunsController alb;
	Artista a;
	
	/* ***************************************************************
	* Metodo: NovoAlbum
	* Funcao: inicializa uma nova instância da janela NovoAlbum
	* Parametros: AlbunsController alb - controller da janela de álbuns
	* 			  Artista a - artista do novo álbum
	* Retorno: nenhum
	*************************************************************** */
	
	public NovoAlbum(AlbunsController alb, Artista a) {
		this.alb = alb;
		this.a = a;
	}
	
	/* ***************************************************************
	* Metodo: start
	* Funcao: configura a aplicação
	* Parametros: Stage stage - janela da aplicação
	* Retorno: void
	*************************************************************** */
	
	@Override 
	public void start(Stage stage) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/TelaNovoAlbum.fxml"));
			Parent root = loader.load();
			Scene scene = new Scene(root);
			NovoAlbumController controller = loader.getController();
			controller.setAlbuns(alb);
			controller.setArtista(a);
			
			stage.setTitle("Novo Álbum de " + a.getNome());
			stage.setScene(scene);
			stage.setResizable(false);
			stage.show();
			
			controller.setStage(stage);
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	/* ***************************************************************
	* Metodo: main
	* Funcao: inicializa a aplicação
	* Parametros: String[] args - vetor de argumentos
	* Retorno: void
	*************************************************************** */
	
	public static void main(String[] args) {
		launch(args);
	}
}