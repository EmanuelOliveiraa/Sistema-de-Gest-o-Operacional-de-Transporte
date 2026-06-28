package entity;

public class Motorista extends Funcionario {
	private String cnh;
	private String catCnh; //cat = categoria
	private String valCnh; //val = validade
	
	
	public String getCnh() {
		return cnh;
	}
	public void setCnh(String cnh) {
		this.cnh = cnh;
	}
	public String getCat_cnh() {
		return catCnh;
	}
	public void setCat_cnh(String cat_cnh) {
		this.catCnh = cat_cnh;
	}
	public String getVal_cnh() {
		return valCnh;
	}
	public void setVal_cnh(String val_cnh) {
		this.valCnh = val_cnh;
	}
}
