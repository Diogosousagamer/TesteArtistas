package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	private Connection conexao;
	
	/* ***************************************************************
	* Metodo: getConnection
	* Funcao: gera a conexão com o banco de dados
	* Parametros: nenhum parametro foi definido para esta funcao
	* Retorno: Connection
	*************************************************************** */
	
	public Connection getConnection() {
		// Inicio do bloco try/catch
		try { // O metodo tentara executar o seguinte bloco de codigo
			// Obtem-se a URL do Driver do PostgreSQL, o qual usaremos para obter
			// a conexao com o banco de dados
			Class.forName("org.postgresql.Driver");
			
			// Url de acesso ao banco
			String url = "jdbc:postgresql://localhost:5432/dsgfm?currentSchema=public";
			String usuario = "seu_usuario";
			String senha = "sua_senha";
			
			// Estabelece a conexao
			conexao = DriverManager.getConnection(url, 
											  usuario, 
											  senha);
		} 
		catch (ClassNotFoundException e) {
			// Caso o Driver nao tiver sido encontrado, lanca uma excecao
			e.printStackTrace();
		}
		catch (SQLException e) {
			// Caso a conexao nao tiver sido estabelecida corretamente, lanca uma excecao
			e.printStackTrace();
		} // Fim do bloco try/catch
		
		// A conexao e retornada
		return conexao;
	}
}