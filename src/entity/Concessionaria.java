package entity;
import java.util.ArrayList;
import java.util.List;
public class Concessionaria {
	private int id;
	private String nome;
	private String cnpj;
	private String endereco_garagem;
	private String telefone;
	
	private List<Onibus> frota = new ArrayList<>();
	private List<Funcionario> funcionarios = new ArrayList<>();
	private List<Linha> linhas = new ArrayList<>();
	
	public List<Onibus> getFrota() {
		return frota;
	}
	public void addFrota(Onibus onibus) {
		frota.add(onibus);
	}
	public List<Funcionario> getFuncionarios() {
		return funcionarios;
	}
	public void setFuncionarios(List<Funcionario> funcionarios) {
		this.funcionarios = funcionarios;
	}
	public List<Linha> getLinhas() {
		return linhas;
	}
	public void setLinhas(List<Linha> linhas) {
		this.linhas = linhas;
	}
	
	
	
	public int getId() {
		return id;
	}
	public void setId(int id_concessionaria) {
		this.id = id_concessionaria;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCnpj() {
		return cnpj;
	}
	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}
	public String getEndereco_garagem() {
		return endereco_garagem;
	}
	public void setEndereco_garagem(String endereco_garagem) {
		this.endereco_garagem = endereco_garagem;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	
	
}
