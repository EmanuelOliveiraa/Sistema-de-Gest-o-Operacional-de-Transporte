package entity;

public class Linha {
	private int id_linha;
	private String nome;
	private String num_linha;
	private String origem;
	private String destino;
	private String tipo_linha;
	
	public int getId_linha() {
		return id_linha;
	}
	public void setId_linha(int id_linha) {
		this.id_linha = id_linha;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getNum_linha() {
		return num_linha;
	}
	public void setNum_linha(String num_linha) {
		this.num_linha = num_linha;
	}
	public String getOrigem() {
		return origem;
	}
	public void setOrigem(String origem) {
		this.origem = origem;
	}
	public String getDestino() {
		return destino;
	}
	public void setDestino(String destino) {
		this.destino = destino;
	}
	public String getTipo_linha() {
		return tipo_linha;
	}
	public void setTipo_linha(String tipo_linha) {
		this.tipo_linha = tipo_linha;
	}
}
