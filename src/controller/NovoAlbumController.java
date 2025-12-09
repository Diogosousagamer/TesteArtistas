package controller;

import java.net.URL;
import java.sql.Date;
import java.util.ArrayList;
import java.util.ResourceBundle;
import dao.AlbumDAO;
import dao.CategoriaDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import model.Album;
import model.Artista;
import model.Categoria;

public class NovoAlbumController implements Initializable {
	/* Componentes da interface */
	
	@FXML
	private TextField txtTitulo;
	
	@FXML
	private Label lblNomeArtista;
	
	@FXML
	private Label lblIdArtista;
	
	@FXML
	private ComboBox<String> cbCategoria;
	
	@FXML
	private DatePicker dpLancamento;
	
	@FXML
	private Spinner<Integer> spFaixas;
	
	@FXML
	private Button btnConfirmar;
	
	/* Atributos */
	
	private AlbumDAO bdAlbuns;
	
	private CategoriaDAO bdCategoria;
	
	private ArrayList<Categoria> categorias;
	
	private AlbunsController alb;
	
	private Artista a;
	
	private Stage stage;
	
	/* ***************************************************************
	* Metodo: initialize
	* Funcao: executa um conjunto de instrucoes durante a inicializacao
	* 		  do programa
	* Parametros: URL url (localizacao)
	*             ResourceBundle rb (pacote de recursos)
	* Retorno: void
	*************************************************************** */
	
	@Override
	public void initialize(URL url, ResourceBundle rb) {
		bdAlbuns = new AlbumDAO();
		bdCategoria = new CategoriaDAO();
		categorias = bdCategoria.listarCategorias();
		
		cbCategoria.setItems(listarNomesCategorias());
		cbCategoria.getSelectionModel().selectFirst();
		spFaixas.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0));
	}
	
	/* ***************************************************************
	* Metodo: confirmarCadastro
	* Funcao: conclui o cadastro de um novo album para o artista
	* Parametros: ActionEvent event - evento gerado ao clicar no botao
	* Retorno: void
	*************************************************************** */
	
	@FXML
	private void confirmarCadastro(ActionEvent event) {
		// Inicio do bloco if
		// Se nenhum dos campos (titulo e lançamento) estiverem vazios
		if (!estaVazio()) {
			// 
			String titulo = txtTitulo.getText();
			long idArtista = Long.parseLong(lblIdArtista.getText());
			
			String nomeCategoria = (String) cbCategoria.getValue();
			Categoria c = buscarCategoria(nomeCategoria);
			long idCategoria = c.getId();
			
			Date lancamento = Date.valueOf(dpLancamento.getValue());
			int faixas = spFaixas.getValue();
			Album album = new Album(titulo, idArtista, idCategoria, lancamento, faixas);
			
			if (bdAlbuns.cadastrarAlbum(album)) {
				fechar();
				alb.atualizarTabela();
				Alert alert = new Alert(AlertType.CONFIRMATION);
				alert.setHeaderText("Álbum cadastrado com sucesso");
				alert.show();
			}
			else {
				Alert alert = new Alert(AlertType.ERROR);
				alert.setHeaderText("Falha em completar o cadastro.");
				alert.show();
			}
		}
		else {
			Alert alert = new Alert(AlertType.WARNING);
			alert.setHeaderText("Termine de preencher os dados para efetuar o cadastro.");
			alert.show();
		}
	}
	
	/* ***************************************************************
	* Metodo: listarNomesCategorias
	* Funcao: obtém os nomes das categorias cadastradas no banco de dados
	* Parametros: nenhum parâmetro foi definido para esta função
	* Retorno: ObservableList<String>
	*************************************************************** */
	
	private ObservableList<String> listarNomesCategorias() {
		ArrayList<String> nomes = new ArrayList<>();
		
		for (int i = 0; i < categorias.size(); i++) {
			Categoria c = categorias.get(i);
			nomes.add(c.getNome());
		}
		
		return FXCollections.observableArrayList(nomes);
	}
	
	/* ***************************************************************
	* Metodo: estaVazio
	* Funcao: verifica se algum componente está vazio
	* Parametros: nenhum parâmetro foi definido para esta função
	* Retorno: boolean
	*************************************************************** */
	
	private boolean estaVazio() {
		if (txtTitulo.getText().isEmpty() || dpLancamento.getValue() == null) {
			return true;
		}
		
		return false;
	}
	
	/* ***************************************************************
	* Metodo: buscarCategoria
	* Funcao: busca uma categoria dentro do banco de dados
	* Parametros: String nome (nome da categoria buscada)
	* Retorno: Categoria
	*************************************************************** */
	
	private Categoria buscarCategoria(String nome) {
		Categoria c = null;
		
		for (int i = 0; i < categorias.size(); i++) {
			Categoria cat = categorias.get(i);
			
			if (cat.getNome().equals(nome)) {
				c = cat;
				break;
			}
		}
	
		return c;
	}
	
	/* ***************************************************************
	* Metodo: setAlbuns
	* Funcao: obtém a instância da página de álbuns
	* Parametros: AlbunsController alb (instância a ser definida)
	* Retorno: void
	*************************************************************** */
	
	public void setAlbuns(AlbunsController alb) {
		this.alb = alb;
	}
	
	/* ***************************************************************
	* Metodo: setArtista
	* Funcao: define o artista do novo álbum a ser cadastrado
	* Parametros: Artista a (artista a ser definido)
	* Retorno: void
	*************************************************************** */
	
	public void setArtista(Artista a) {
		this.a = a;
		lblNomeArtista.setText(a.getNome());
		lblIdArtista.setText(Long.toString(a.getId()));
	}
	
	/* ***************************************************************
	* Metodo: setStage
	* Funcao: define a janela na qual a tela esta sendo executada
	* Parametros: Stage stage (janela a ser definida)
	* Retorno: void
	*************************************************************** */
	
	public void setStage(Stage stage) {
		this.stage = stage;
		
		stage.setOnCloseRequest(event -> {
			bdAlbuns.fecharConexao();
			bdCategoria.fecharConexao();
		});
	}
	
	/* ***************************************************************
	* Metodo: fechar
	* Funcao: fecha a tela
	* Parametros: nenhum parametro foi definido para esta funcao
	* Retorno: void
	*************************************************************** */
	
	private void fechar() {
		bdAlbuns.fecharConexao();
		bdCategoria.fecharConexao();
		Stage stage = (Stage) btnConfirmar.getScene().getWindow();
		stage.close();
	}
}