package controller;

import java.util.ArrayList;
import java.util.List;

import entity.Funcionario;

public class FuncionarioController {
	private List<Funcionario> funcinarios = new ArrayList<>();

	public void add(Funcionario funcionario) {
		funcinarios.add(funcionario);
	}
	
	public void remove(Funcionario funcionario) {
		funcinarios.remove(funcionario);
	}
	
	public Funcionario getFuncionario(int id) {
		for(Funcionario funcionario : funcinarios) {
			if(funcionario.getId_funcionario() == id) {
				return funcionario;
			}
		}
		return null;
	}
	
	public List<Funcionario> getList() {
		return funcinarios;
	}

	
	
}
