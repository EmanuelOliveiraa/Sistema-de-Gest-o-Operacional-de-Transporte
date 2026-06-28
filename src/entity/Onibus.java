package entity;

public class Onibus {
	private int id_onibus;
	private String prefixo;
	private String placa;
	private String modelo;
	private String status_operacional;
	private int ano_fabricacao;
	private int cap_passageiros;
	public int getId_onibus() {
		return id_onibus;
	}
	public void setId_onibus(int id_onibus) {
		this.id_onibus = id_onibus;
	}
	public String getPrefixo() {
		return prefixo;
	}
	public void setPrefixo(String prefixo) {
		this.prefixo = prefixo;
	}
	public String getPlaca() {
		return placa;
	}
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getStatus_operacional() {
		return status_operacional;
	}
	public void setStatus_operacional(String status_operacional) {
		this.status_operacional = status_operacional;
	}
	public int getAno_fabricacao() {
		return ano_fabricacao;
	}
	public void setAno_fabricacao(int ano_fabricacao) {
		this.ano_fabricacao = ano_fabricacao;
	}
	public int getCap_passageiros() {
		return cap_passageiros;
	}
	public void setCap_passageiros(int cap_passageiros) {
		this.cap_passageiros = cap_passageiros;
	}
	
}
