package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import JDBC.Conexao;
import model.Album;
import model.Artista;

public class AlbumDAO {
	private Connection con;
	
	public AlbumDAO() {
		con = new Conexao().getConnection();
	}
	
	public boolean cadastrarAlbum(Album alb) {
		try {
			String sql = "INSERT INTO Album (titulo, id_artista, id_categoria, lancamento, faixas) "
					     + "VALUES (?, ?, ?, ?, ?)";
			PreparedStatement stmt = con.prepareStatement(sql);
			
			stmt.setString(1, alb.getTitulo());
			stmt.setLong(2, alb.getIdArtista());
			stmt.setLong(3, alb.getIdCategoria());
			stmt.setDate(4, alb.getLancamento());
			stmt.setInt(5, alb.getFaixas());
			
			stmt.execute();
			stmt.close();
			
			return true;
		}
		catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean modificarAlbum(Album alb) {
		try {
			String sql = "UPDATE Album SET titulo = ?, id_artista = ?, id_categoria = ?, lancamento = ? , faixas = ?"
					     + " WHERE titulo = ? AND id_artista = ?";
			PreparedStatement stmt = con.prepareStatement(sql);
			
			stmt.setString(1, alb.getTitulo());
			stmt.setLong(2, alb.getIdArtista());
			stmt.setLong(3, alb.getIdCategoria());
			stmt.setDate(4, alb.getLancamento());
			stmt.setInt(5, alb.getFaixas());
			stmt.setString(6, alb.getTitulo());
			stmt.setLong(7, alb.getIdArtista());
			
			stmt.execute();
			stmt.close();
			
			return true;
		}
		catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public ArrayList<Album> visualizarAlbuns(Artista a) {
		try {
			ArrayList<Album> albuns = new ArrayList<>();
			String sql = "SELECT titulo, lancamento, faixas " +
						 "FROM Album alb JOIN Artista a ON alb.id_artista = a.id_artista " +
					     "WHERE alb.id_artista = ? ORDER BY lancamento DESC";
			PreparedStatement stmt = con.prepareStatement(sql);
			stmt.setLong(1, a.getId());
			ResultSet consulta = stmt.executeQuery();
			
			while (consulta.next()) {
				String titulo = consulta.getString("titulo");
				Date lancamento = consulta.getDate("lancamento");
				int faixas = consulta.getInt("faixas");
				Album alb = new Album(titulo, lancamento, faixas);
				albuns.add(alb);
			}
			
			return albuns;
		}
		catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public void fecharConexao() {
		try {
			con.close();
			System.out.println("Conexão fechada com sucesso!");
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
