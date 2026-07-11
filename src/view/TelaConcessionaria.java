package view;

import java.util.Scanner;

import controller.ConcessionariaController;
import entity.Concessionaria;

public class TelaConcessionaria {
	private ConcessionariaController controller;
	private Scanner imput = new Scanner(System.in);
	
	public TelaConcessionaria(ConcessionariaController controller) {
		this.controller =  controller;
	}

	public void principal() {
		System.out.println("TELA CONCESSIONARIA");
		System.out.println("1. ADICIONAR");
		System.out.println("2. LISTAR");
		System.out.println("3. EDITAR");
		System.out.println("4. REMOVER");
		System.out.println("0. SAIR");

	}

	public void add() {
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
		controller.add(concessionaria);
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
	
	public void list() {
		for(Concessionaria concessionaria : controller.getList()) {
			System.out.println("LISTA DE CONCESSIONARIAS");
			mostrar(concessionaria);
		}
	}
	
	public void edit() {
		System.out.println("ESCOLHA A CONCESSIONARIA PARA EDITAR");
		System.out.println("ID: ");
		int id = imput.nextInt();
		System.out.print("NOME: ");
		controller.get(id).setNome(imput.nextLine());
		System.out.print("CNPJ: ");
		controller.get(id).setCnpj(imput.nextLine());
		System.out.print("ENDEREÇO DA GARAGEM: ");
		controller.get(id).setEndereco_garagem(imput.nextLine());
		System.out.print("TELEONE: ");
		controller.get(id).setTelefone(imput.nextLine());
	}
	
	public void remove() {
		Concessionaria concessionaria;
		System.out.println("ESCOLHA A CONCESSIONARI PARA REMOVER");
		//fazer veriicação do id
		concessionaria = controller.get(imput.nextInt());
		controller.remove(concessionaria);
	}
	
	public void escolherConc() {
		System.out.println("ESCOLHA A CONCESSIONARIA PELO ID");
	}
	


	
}
