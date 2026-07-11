package sistema;
import java.util.Scanner;

import controller.ConcessionariaController;
import controller.FuncionarioController;
import controller.LinhaController;
import controller.OnibusController;
import view.TelaCobrador;
import view.TelaConcessionaria;
import view.TelaFuncionario;
import view.TelaLinha;
import view.TelaMotorista;
import view.TelaOnibus;

public class SistemaDeGerenciamento {
	static OnibusController ctlOnibus = new OnibusController();
	static ConcessionariaController ctlConcessionaria = new ConcessionariaController();
	static LinhaController ctlLinha = new LinhaController();
	static FuncionarioController ctlFuncionario = new FuncionarioController();
	
	static TelaOnibus telaOnibus = new TelaOnibus(ctlOnibus);
	static TelaLinha telaLinha = new TelaLinha(ctlLinha);
	static TelaConcessionaria telaConcessionaria = new TelaConcessionaria(ctlConcessionaria);
	static TelaMotorista telaMotorista = new TelaMotorista(ctlFuncionario, ctlConcessionaria);
	static TelaCobrador telaCobrador = new TelaCobrador(ctlFuncionario, ctlConcessionaria);
	static TelaFuncionario telaFuncionario = new TelaFuncionario(ctlFuncionario);
	static Scanner imput = new Scanner(System.in);
	
	static void principal() {
		int opcao;
		do { 
			System.out.println("TELA PRINCIPAL");
			System.out.println("1. CONCESSIONARIA");
			System.out.println("2. FUNCIONARIOS");
			System.out.println("3. FROTA");
			System.out.println("4. LINHA");
			System.out.println("0. SAIR");
			opcao = imput.nextInt();
			switch (opcao) {
				case 1: Concessionaria();	break;
				case 2:	Funcionarios();		break;
				case 3:	Onibus(); /*TODO aqui deve ser apenas a visao geral*/		break;
				case 4:	Linha();			break;
				case 5:	// TODO Escalhas	break;
				default:	break;
			}
		}while(opcao != 0);
	}
	static void Concessionaria() {
		int opcao;
		do { 
			telaConcessionaria.principal(); // maal termina e ja mostra isso 
			opcao = imput.nextInt();
			switch (opcao) {
				case 1: telaConcessionaria.add();		break;
				case 2: telaConcessionaria.list();		break;
				case 3: telaConcessionaria.edit();		break;
				case 4: telaConcessionaria.remove();	break;
				case 5: // TODO tela onibus crud 		break;
				case 6: // TODO tela funcionario crud	break;
				case 7: // TODO listar linha da conc				break;
				default:	break;
				
			}
		}while(opcao != 0); //trocar as outra tb
	}
	static void Linha() {
		int opcao;
		do { 
			telaLinha.principal();
			opcao = imput.nextInt();
			switch (opcao) {
				case 1: telaLinha.add();		break;
				case 2: telaLinha.list();		break;
				case 3: telaLinha.edit();		break;
				case 4: telaLinha.remove();		break;
				default:	break;
			}
		}while(opcao != 0);
	}
	
	static void Onibus() {
		int opcao;
		do { 
			telaOnibus.principal();
			opcao = imput.nextInt();
			switch (opcao) {
				case 1: telaOnibus.add();		break;
				case 2: telaOnibus.list();		break;
				case 3: telaOnibus.edit();		break;
				case 4: telaOnibus.remove();	break;
				default:	break;
			}
		}while(opcao != 0);
	}
	
	static void Funcionarios() {
		int opcao;
		do {
			telaFuncionario.principal();
			opcao = imput.nextInt();
			switch (opcao) {
				case 1: telaFuncionario.listar();		break;
				case 2: telaMotorista.listar();		break;
				case 3: telaCobrador.listar();		break;
				case 0: opcao = 0;		break;
				default:	break;
			}
			
		}while(opcao != 0);
	}
	public static void main(String[] args) {
		principal();
	}

}
