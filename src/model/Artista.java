package model;

public class Artista {
	private long id;
	private String nome;
	
	public Artista() {
		
	}
	
	public Artista(String nome) {
		this.nome = nome;
	}
	
	public Artista(long id, String nome) {
		this.id = id;
		this.nome = nome;
	}
	
	public void setId(long id) {
		this.id = id;
	}
	
	public long getId() {
		return id;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getNome() {
		return nome;
	}
}