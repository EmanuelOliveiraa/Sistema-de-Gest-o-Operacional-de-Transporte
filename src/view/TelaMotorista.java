package view;

import java.util.Scanner;
import controller.ConcessionariaController;
import controller.FuncionarioController;
import entity.Concessionaria;
import entity.Funcionario;
import entity.Motorista;

public class TelaMotorista {
	FuncionarioController controllerFuncionario;
	ConcessionariaController controllerConc;
	public TelaMotorista(FuncionarioController controllerFuncionario, ConcessionariaController controllerConc) {
		this.controllerFuncionario = controllerFuncionario;
		this.controllerConc = controllerConc;
	}
	
	private Scanner imput = new Scanner(System.in);
	
	public void cadastro() {
		Motorista motorista = new Motorista();
		int id = imput.nextInt();
		System.out.println("CADASTRO DE MOTORISTA");
		System.out.print("ID: ");
		motorista.setId_funcionario(imput.nextInt());
		imput.nextLine();
		System.out.print("NOME: ");
		motorista.setNome(imput.nextLine());
		System.out.print("CPF: ");
		motorista.setCpf(imput.nextLine());
		System.out.print("TELEFONE: ");
		motorista.setTelefone(imput.nextLine());
		System.out.print("CARGO: ");
		motorista.setCargo(imput.nextLine());
		System.out.print("DATA DE ADIMISSÃO: ");
		motorista.setData_admissao(imput.nextInt());
		System.out.print("CNH: ");
		motorista.setCnh(imput.nextLine());
		System.out.print("CATEGORIA CNH: ");
		motorista.setCat_cnh(imput.nextLine());
		System.out.print("VALIDADE CNH: ");
		motorista.setVal_cnh(imput.nextLine());
		controllerConc.addMotorista(controllerConc.get(id), motorista);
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

