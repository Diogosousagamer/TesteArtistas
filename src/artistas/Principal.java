package artistas;

import java.io.IOException;
import controller.PrincipalController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Principal extends Application {
	
	/* ***************************************************************
	* Metodo: start
	* Funcao: configura a aplicação
	* Parametros: Stage stage - janela da aplicação
	* Retorno: void
	*************************************************************** */
	
	public void start(Stage stage) {
		// Inicio do bloco try/catch
		try {
			// Carrega o arquivo FXML para carregar uma nova cena
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/TelaPrincipal.fxml"));
			Parent root = loader.load();
			Scene scene = new Scene(root);
			PrincipalController p = loader.getController();
			
			// Configura a janela da aplicação antes de inicializá-la
			stage.setTitle("Tabela de Artistas");
			stage.setScene(scene);
			stage.setResizable(false);
			stage.show();
			
			// Carrega a janela dentro do controller
			p.setStage(stage);
		} 
		catch (IOException e) {
			// Em caso de exceção, ela é impressa no terminal
			e.printStackTrace();
		} // Fim do bloco try/catch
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