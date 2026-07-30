package view;

import java.util.List;
import java.util.Scanner;

import model.Concessionaria;

public class TelaConcessionaria {
	private Scanner imput = new Scanner(System.in);
	
	

	public void principal() {
		System.out.println("TELA CONCESSIONARIA");
		System.out.println("1. ADICIONAR");
		System.out.println("2. LISTAR");
		System.out.println("3. EDITAR");
		System.out.println("4. REMOVER");
		System.out.println("0. SAIR");

	}

	public Concessionaria cadastro() {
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
		return concessionaria;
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
	
	public void list(List<Concessionaria> list) {
		for(Concessionaria concessionaria : list) {
			System.out.println("LISTA DE CONCESSIONARIAS");
			mostrar(concessionaria);
		}
	}
	
	public void edit(Concessionaria concessionaria) {
		System.out.print("NOME: ");
		concessionaria.setNome(imput.nextLine());
		System.out.print("CNPJ: ");
		concessionaria.setCnpj(imput.nextLine());
		System.out.print("ENDEREÇO DA GARAGEM: ");
		concessionaria.setEndereco_garagem(imput.nextLine());
		System.out.print("TELEONE: ");
		concessionaria.setTelefone(imput.nextLine());
	}
	
	public void remove(Concessionaria concessionaria) {
		System.out.println("CONCESSIONARIA " + concessionaria.getNome() + " REMOVIDA");
	}
	
	public int escolherConc() {
		System.out.println("ESCOLHA A CONCESSIONARIA PELO ID");
		int id = imput.nextInt();
		imput.nextLine();
		return id;
	}
	
	
}
