package view;

import java.util.Scanner;

import controller.FuncionarioController;
import entity.Funcionario;

public class TelaFuncionario {
	FuncionarioController controller;
	

	public TelaFuncionario(FuncionarioController controller) {
		this.controller = controller;
	}
	public void principal() {
		System.out.println("TELA FUNCIONARIOS");
		System.out.println("1.TODOS FUNCIONARIOS");
		System.out.println("2.MOTORISTA");
		System.out.println("3.COBRADOR");
		System.out.println("0.SAIR");
	}
	
	public void listar() {
		for(Funcionario funcionario : controller.getList()) {
			mostrar(funcionario);
		}
	}

	public void mostrar(Funcionario funcionario) {
		System.out.println("ID: " + funcionario.getId_funcionario());
		System.out.println("NOME: " + funcionario.getNome());
		System.out.print("CARGO: " + funcionario.getCargo());
	}
}
