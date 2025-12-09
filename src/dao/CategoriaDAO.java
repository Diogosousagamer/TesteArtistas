package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import JDBC.Conexao;
import model.Categoria;

public class CategoriaDAO {
	private Connection con;
	
	public CategoriaDAO() {
		con = new Conexao().getConnection();
	}
	
	public ArrayList<Categoria> listarCategorias() {
		try {
			ArrayList<Categoria> categorias = new ArrayList<>();
			String sql = "SELECT * FROM Categoria";
			PreparedStatement stmt = con.prepareStatement(sql);
			ResultSet consulta = stmt.executeQuery();
			
			while (consulta.next()) {
				long id = consulta.getLong("id_categoria");
				String nome = consulta.getString("nome_categoria");
				Categoria c = new Categoria(id, nome);
				categorias.add(c);
			}
			
			return categorias;
		}
		catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public void fecharConexao() {
		try {
			con.close();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
