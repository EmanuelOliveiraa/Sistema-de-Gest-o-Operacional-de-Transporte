package view;

import java.util.Scanner;

import controller.LinhaController;
import entity.Concessionaria;
import entity.Linha;

public class TelaLinha {
	private Scanner imput = new Scanner(System.in);
	private LinhaController controller;
	
	public TelaLinha(LinhaController controller) {
		this.controller = controller;
	}
	
	public void principal() {
		System.out.println("TELA LINHA");
		System.out.println("1. ADICIONAR");
		System.out.println("2. LISTAR");
		System.out.println("3. EDITAR");
		System.out.println("4. REMOVER");
	}
	
	public void add() {
		Linha linha = new Linha();
		System.out.println("CADASTRO DE LINHA");
		System.out.print("ID: ");
		linha.setId_linha(imput.nextInt());
		imput.nextLine();
		System.out.print("NOME: ");
		linha.setNome(imput.nextLine());
		System.out.print("NUMERO DA LINHA: ");
		linha.setNum_linha(imput.nextLine());
		System.out.print("ORIGEM: ");
		linha.setOrigem(imput.nextLine());
		System.out.print("DESTINO: ");
		linha.setDestino(imput.nextLine());
		//tipo linha mas nao sei se faz sentido
		controller.add(linha);
	}
	
	public void mostrar(Linha linha) {
		System.out.print("ID: ");
		System.out.println(linha.getId_linha());
		System.out.print("NOME: ");
		System.out.println(linha.getNome());
		System.out.print("NUM_LINHA: ");
		System.out.println(linha.getNum_linha());
		System.out.print("ORIGEM: ");
		System.out.println(linha.getOrigem());
		System.out.print("DESTINO: ");
		System.out.println(linha.getDestino());
	}
	
	public void list() {
		for(Linha linha : controller.getList()) {
			System.out.println("LISTA DE LINHAS");
			mostrar(linha);
		}
	}
	
	public void edit() {
		System.out.println("ESCOLHA A CONCESSIONARIA PARA EDITAR");
		System.out.println("ID: ");
		int id = imput.nextInt();
		System.out.print("NOME: ");
		controller.getLinha(id).setNome(imput.nextLine());
		System.out.print("NUMERO DA LINHA: ");
		controller.getLinha(id).setNum_linha(imput.nextLine());
		System.out.print("ORIGEM: ");
		controller.getLinha(id).setOrigem(imput.nextLine());
		System.out.print("DESTINO: ");
		controller.getLinha(id).setDestino(imput.nextLine());
	}
	
	public void remove() {
		Linha linha;
		System.out.println("ESCOLHA A LINHA PARA REMOVER");
		//TODO fazer veriicação do id
		linha = controller.getLinha(imput.nextInt());
		controller.remove(linha);
	}
	
}
