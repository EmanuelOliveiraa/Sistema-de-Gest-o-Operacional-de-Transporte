package entity;

public abstract class Funcionario {
	private int idFuncionario;
	private String nome;
	private String cpf;
	private String telefone;
	private String cargo;
	private String turno;
	private int dataAdmissao;
	
	private Concessionaria concessionaria;
	
	public Concessionaria getConcessionaria() {
		return concessionaria;
	}
	
	public void setConcessionaria(Concessionaria concessionaria) {
		this.concessionaria = concessionaria;
	}
	public int getId_funcionario() {
		return idFuncionario;
	}
	public void setId_funcionario(int id_funcionario) {
		this.idFuncionario = id_funcionario;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	public String getTurno() {
		return turno;
	}
	public void setTurno(String turno) {
		this.turno = turno;
	}
	public int getData_admissao() {
		return dataAdmissao;
	}
	public void setData_admissao(int data_admissao) {
		this.dataAdmissao = data_admissao;
	}
	
}
