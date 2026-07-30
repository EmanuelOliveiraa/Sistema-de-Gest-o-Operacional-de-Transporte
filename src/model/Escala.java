package entity;

public class Escala {
	private int id_escala;
	private String nome;
	private String data;
	private String h_saida;
	private String h_retorno;
	private String turno;
	
	private Onibus onibus;
	private Linha linha;
	private Motorista motorista;
	private Cobrador cobrador;
	
	public int getId_escala() {
		return id_escala;
	}
	public Onibus getOnibus() {
		return onibus;
	}
	public void setOnibus(Onibus onibus) {
		this.onibus = onibus;
	}
	public Linha getLinha() {
		return linha;
	}
	public void setLinha(Linha linha) {
		this.linha = linha;
	}
	public Motorista getMotorista() {
		return motorista;
	}
	public void setMotorista(Motorista motorista) {
		this.motorista = motorista;
	}
	public Cobrador getCobrador() {
		return cobrador;
	}
	public void setCobrador(Cobrador cobrador) {
		this.cobrador = cobrador;
	}
	public void setId_escala(int id_escala) {
		this.id_escala = id_escala;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getH_saida() {
		return h_saida;
	}
	public void setH_saida(String h_saida) {
		this.h_saida = h_saida;
	}
	public String getH_retorno() {
		return h_retorno;
	}
	public void setH_retorno(String h_retorno) {
		this.h_retorno = h_retorno;
	}
	public String getTurno() {
		return turno;
	}
	public void setTurno(String turno) {
		this.turno = turno;
	}
}
