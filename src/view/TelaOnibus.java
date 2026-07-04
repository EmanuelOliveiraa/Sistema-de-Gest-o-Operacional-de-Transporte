package view;

import java.util.Scanner;

import controller.OnibusController;
import entity.Onibus;

public class TelaOnibus {
	OnibusController controller;
	public TelaOnibus(OnibusController controller) {
		this.controller =  controller;
	}
	Scanner imput = new Scanner(System.in);

	public void cadastro() {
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
		controller.cadastrarOnibus(onibus);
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
	
	

}
