package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import JDBC.Conexao;
import model.Artista;

public class ArtistaDAO {
	private Connection con;
	
	/* ***************************************************************
	* Metodo: ArtistaDAO
	* Funcao: inicializa uma nova instância da classe ArtistaDAO
	* Parametros: nenhum parametro foi definido para esta função
	* Retorno: nenhum
	*************************************************************** */
	
	public ArtistaDAO() {
		// Abre uma nova conexão com o banco de dados
		con = new Conexao().getConnection();
	}
	
	/* ***************************************************************
	* Metodo: cadastrarArtista
	* Funcao: cadastra um novo artista dentro do banco de dados
	* Parametros: Artista a - artista a ser cadastrado
	* Retorno: boolean
	*************************************************************** */
	
	public boolean cadastrarArtista(Artista a) {
		// Inicio do bloco try/catch
		try { // O método tenta
			// Inicia um novo INSERT para inserir os dados do artista no banco de dados
			String sql = "INSERT INTO Artista (nome_artista) VALUES (?);";
			
			// Completa o comando INSERT com os dados do artista (nome) a ser inserido
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, a.getNome());
			
			// Executa e fecha o comando
			stmt.execute();
			stmt.close();
			
			// Retorna um valor verdadeiro
			return true;
		}
		catch (SQLException e) {
			// Em caso de exceção, ela é lançada no terminal e o método retorna um valor falso
			e.printStackTrace();
			return false;
		} // Fim do bloco try/catch
	}
	
	/* ***************************************************************
	* Metodo: modificarArtista
	* Funcao: modifica o registro de um artista no banco de dados
	* Parametros: Artista a - artista a ser modificado
	* Retorno: boolean
	*************************************************************** */
	
	public boolean modificarArtista(Artista a) {
		try {
			String sql = "UPDATE Artista SET nome_artista = ? WHERE id_artista = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, a.getNome());
			stmt.setLong(2, a.getId());
			stmt.execute();
			stmt.close();
			return true;
		}
		catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	/* ***************************************************************
	* Metodo: removerArtista
	* Funcao: remove o registro de um artista no banco de dados
	* Parametros: Artista a - artista a ser removido
	* Retorno: boolean
	*************************************************************** */
	
	public boolean removerArtista(Artista a) {
		try {
			String sql = "DELETE FROM Artista WHERE nome_artista = ?;";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, a.getNome());
			stmt.execute();
			stmt.close();
			return true;
		}
		catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	/* ***************************************************************
	* Metodo: obterArtistas
	* Funcao: obtêm os dados de todos os artistas cadastrados até então
	* 		  no banco de dados
	* Parametros: nenhum parâmetro foi definido para esta função
	* Retorno: ArrayList<Artista>
	*************************************************************** */
	
	public ArrayList<Artista> obterArtistas() {
		// Inicio do bloco try/catch
		try { // O método tenta
			// Gera a ArrayList de artistas
			ArrayList<Artista> artistas = new ArrayList<>();
			
			// Executa um SELECT para obter os dados de todos os artistas 
			// cadastrados no banco de dados e obtêm o resultado
			String sql = "SELECT * FROM Artista ORDER BY id_artista";
			PreparedStatement stmt = con.prepareStatement(sql);
			ResultSet consulta = stmt.executeQuery();
			
			// Inicio do bloco while
			// Enquanto a consulta ainda tiver resultados
			while (consulta.next()) {
				// Obtém os dados essenciais do artista encontrado
				long id = consulta.getLong("id_artista");
				String nome = consulta.getString("nome_artista");
				
				// Inicializa um novo artista e o insere na ArrayList
				Artista a = new Artista(id, nome);
				artistas.add(a);
			} // Fim do bloco while
			
			// Fecha a consulta
			consulta.close();
			stmt.close();
			
			// A lista é retornada
			return artistas;
		}
		catch (SQLException e) {
			// Em caso de exceção, ela é lançada no terminal e o método não retorna nada
			e.printStackTrace();
			return null;
		} // Fim do bloco try/catch
	}
	
	public Artista encontrarPorNome(String nome) {
		try {
			String sql = "SELECT * FROM Artista WHERE id_artista = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setString(1, nome);
			ResultSet res = stmt.executeQuery();
			Artista a = null;
			
			if (res.next()) {
				long id = res.getLong("id_artista");
				String artNome = res.getString("nome_artista");
				a = new Artista(id, artNome);
			}
			
			return a;
		} 
		catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	/* ***************************************************************
	* Metodo: fecharConexao
	* Funcao: encerra a conexão com o banco de dados
	* Parametros: nenhum parâmetro foi definido para esta função
	* Retorno: void
	*************************************************************** */
	
	public void fecharConexao() {
		// Inicio do bloco try/catch
		try {
			// O método tenta fechar a conexão
			con.close();
			System.out.println("Conexão fechada com sucesso!");
		}
		catch (SQLException e) {
			// Em caso de exceção, ela é lançada no terminal
			e.printStackTrace();
		} // Fim do bloco try/catch
	}
}