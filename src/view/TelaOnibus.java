package view;

import java.util.Scanner;

import controller.OnibusController;
import entity.Onibus;

public class TelaOnibus {
	OnibusController controller;
	public TelaOnibus(OnibusController controller) {
		this.controller =  controller;
	}
	private Scanner imput = new Scanner(System.in);

		
	public void principal() {
		System.out.println("TELA ONIBUS");
		System.out.println("1. ADICIONAR");
		System.out.println("2. LISTAR");
		System.out.println("3. EDITAR");
		System.out.println("4. REMOVER");
	}
	
	public void add() {
		Onibus onibus = new Onibus();
		System.out.println("CADASTRO DE ONIBUS");
		System.out.print("ID: ");
		onibus.setId(imput.nextInt());
		imput.nextLine();
		System.out.print("PREFIXO: ");
		onibus.setPrefixo(imput.nextLine());
		System.out.print("PLACA: ");
		onibus.setPlaca(imput.nextLine());
		System.out.print("MODELO: ");
		onibus.setModelo(imput.nextLine());
		System.out.print("STATUS OPERACIONAL: ");
		onibus.setStatus_operacional(imput.nextLine());
		System.out.print("ANO FABRICAÇÃO: ");
		onibus.setAno_fabricacao(imput.nextInt());
		System.out.print("CAP DE PASSAGEIROS: ");
		onibus.setCap_passageiros(imput.nextInt());
		controller.add(onibus);
	}
	
	public void mostrar(Onibus onibus) {
		System.out.print("ID: ");
		System.out.println(onibus.getId());
		System.out.print("PREFIXO: ");
		System.out.println(onibus.getPrefixo());
		System.out.print("PLACA: ");
		System.out.println(onibus.getPlaca());
		System.out.print("MODELO: ");
		System.out.println(onibus.getModelo());
		System.out.print("STATUS: ");
		System.out.println(onibus.getStatus_operacional());
		System.out.print("CAP. PASSAGEIROS: ");
		System.out.println(onibus.getCap_passageiros());
		System.out.print("ANO: ");
		System.out.println(onibus.getAno_fabricacao());
		System.out.print("CONCESSIONARIA: ");
		System.out.println(onibus.getConcessionaria().getNome());
	}
	
	public void list() {
		for(Onibus onibus : controller.getList()) {
			mostrar(onibus);
		}
	}
	
	public void edit() {
		System.out.println("ESCOLHA A CONCESSIONARIA PARA EDITAR");
		System.out.println("ID: ");
		int id = imput.nextInt();
		System.out.print("PREFIXO: ");
		controller.get(id).setPrefixo(imput.nextLine());
		System.out.print("PLACA: ");
		controller.get(id).setPlaca(imput.nextLine());
		System.out.print("MODELO: ");
		controller.get(id).setModelo(imput.nextLine());
		System.out.print("STATUS OPERACIONAL: ");
		controller.get(id).setStatus_operacional(imput.nextLine());
		System.out.print("ANO FABRICAÇÃO: ");
		controller.get(id).setAno_fabricacao(imput.nextInt());
		System.out.print("CAP DE PASSAGEIROS: ");
		controller.get(id).setCap_passageiros(imput.nextInt());
	}
	
	public void remove() {
		Onibus onibus;
		System.out.println("ESCOLHA O ONIBUS PARA REMOVER");
		//TODO fazer verificaçao do id
		onibus = controller.get(imput.nextInt());
		controller.remove(onibus);
	}

}
