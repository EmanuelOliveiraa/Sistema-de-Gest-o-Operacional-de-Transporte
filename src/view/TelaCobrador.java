package view;

import java.util.Scanner;

import controller.ConcessionariaController;
import controller.FuncionarioController;
import entity.Cobrador;
import entity.Concessionaria;
import entity.Funcionario;

public class TelaCobrador {
	FuncionarioController controllerFuncionario;
	ConcessionariaController controllerConc;
	
	public TelaCobrador(FuncionarioController controllerFuncionario, ConcessionariaController controllerConc) {
		this.controllerFuncionario = controllerFuncionario;
		this.controllerConc = controllerConc;
	}
	
	private Scanner imput = new Scanner(System.in);
	public void cadastro() {
		Cobrador cobrador = new Cobrador();
		int id = imput.nextInt();
		System.out.println("CADASTRO DE MOTORISTA");
		System.out.print("ID: ");
		cobrador.setId_funcionario(imput.nextInt());
		imput.nextLine();
		System.out.print("NOME: ");
		cobrador.setNome(imput.nextLine());
		System.out.print("CPF: ");
		cobrador.setCpf(imput.nextLine());
		System.out.print("TELEFONE: ");
		cobrador.setTelefone(imput.nextLine());
		System.out.print("CARGO: ");
		cobrador.setCargo(imput.nextLine());
		System.out.print("DATA DE ADIMISSÃO: ");
		cobrador.setData_admissao(imput.nextInt());
		System.out.print("MATRICULA FUNCIONAL: ");
		cobrador.setMat_funcional(imput.nextLine());
		controllerConc.addMotorista(controllerConc.get(id), cobrador);
	}
	
	public void listar() {
		Concessionaria concessionaria = controllerConc.get(imput.nextInt());
		for(Funcionario funcionario : concessionaria.getFuncionarios()) {
			mostrar(funcionario);
		}
	}

	public void mostrar(Funcionario funcionario) {
		System.out.println("ID: " + funcionario.getId_funcionario());
		System.out.println("NOME: " + funcionario.getNome());
		System.out.print("CARGO: " + funcionario.getCargo());
	}
}
