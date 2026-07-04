package view;

import java.util.Scanner;

import controller.ConcessionariaController;
import entity.Concessionaria;

public class TelaConcessionaria {
	private ConcessionariaController controller;
	Scanner imput = new Scanner(System.in);
	
	public TelaConcessionaria(ConcessionariaController controller) {
		this.controller =  controller;
	}

	public void cadastro() {
		Concessionaria concessionaria = new Concessionaria();
		System.out.println("CADASTRO DE CONCESSIONARIA");
		System.out.print("ID: ");
		concessionaria.setId(imput.nextInt());
		imput.nextLine();
		System.out.print("NOME: ");
		concessionaria.setNome(imput.nextLine());
		System.out.print("CNPJ: ");
		concessionaria.setCnpj(imput.nextLine());
		System.out.print("ENDEREÇO DA GARAGEM: ");
		concessionaria.setEndereco_garagem(imput.nextLine());
		System.out.print("TELEONE: ");
		concessionaria.setTelefone(imput.nextLine());
		controller.cadastrarConcessionaria(concessionaria);
	}
	
	public void mostrar(Concessionaria concessionaria) {
		System.out.print("ID: ");
		System.out.println(concessionaria.getId());
		System.out.print("NOME: ");
		System.out.println(concessionaria.getNome());
		System.out.print("CNPJ: ");
		System.out.println(concessionaria.getCnpj());
		System.out.print("ENDEREÇO DA GARAGEM: ");
		System.out.println(concessionaria.getEndereco_garagem());
		System.out.print("TELEFONE: ");
		System.out.println(concessionaria.getTelefone());
		
	}
	
	public void listagem() {
		for(Concessionaria concessionaria : controller.getListConcessionaria()) {
			System.out.println("LISTA DE CONCESSIONARIAS");
			mostrar(concessionaria);
		}
	}
	public void escolherConc() {
		System.out.println("ESCOLHA A CONCESSIONARIA PELO ID");
	}
	


	
}
