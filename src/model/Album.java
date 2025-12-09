package model;
import java.sql.Date;

public class Album {
	private long id;
	
	private String titulo;
	
	private long idArtista;
	
	private long idCategoria;
	
	private Date lancamento;
	
	private int faixas;
	
	public Album() {
		
	}
	
	public Album(String titulo, Date lancamento, int faixas) {
		this.titulo = titulo;
		this.lancamento = lancamento;
		this.faixas = faixas;
	}
	
	public Album(String titulo, long idArtista, long idCategoria, Date lancamento, int faixas) {
		this.titulo = titulo;
		this.idArtista = idArtista;
		this.idCategoria = idCategoria;
		this.lancamento = lancamento;
		this.faixas = faixas;
	}
	
	public Album(long id, String titulo, Date lancamento, int faixas) {
		this.id = id;
		this.titulo = titulo;
		this.lancamento = lancamento;
		this.faixas = faixas;
	}
	
	public Album(long id, String titulo, long idArtista, long idCategoria, Date lancamento, int faixas) {
		this.id = id;
		this.titulo = titulo;
		this.idArtista = idArtista;
		this.idCategoria = idCategoria;
		this.lancamento = lancamento;
		this.faixas = faixas;
	}
	
	public void setId(long id) {
		this.id = id;
	}
	
	public long getId() {
		return id;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public void setIdArtista(long idArtista) {
		this.idArtista = idArtista;
	}
	
	public long getIdArtista() {
		return idArtista;
	}
	
	public void setIdCategoria(long idCategoria) {
		this.idCategoria = idCategoria;
	}
	
	public long getIdCategoria() {
		return idCategoria;
	}
	
	public void setLancamento(Date lancamento) {
		this.lancamento = lancamento;
	}
	
	public Date getLancamento() {
		return lancamento;
	}
	
	public void setFaixas(int faixas) {
		this.faixas = faixas;
	}
	
	public int getFaixas() {
		return faixas;
	}
}