package controller;

import java.util.ArrayList;
import java.util.List;

import model.Concessionaria;
import model.Funcionario;
import view.TelaConcessionaria;
import view.TelaOnibus;

public class ConcessionariaController {
	private TelaConcessionaria tela;
	private List<Concessionaria> concessionarias = new ArrayList<>();
	public ConcessionariaController(TelaConcessionaria tela) {
		this.tela = tela;
	}
	
	public void add() {
		Concessionaria concessionaria = tela.cadastro();
		//TODO fazer a verificaçao dos dados
		concessionarias.add(concessionaria);
	}
	
	public void remove() {
		tela.list(concessionarias);
		int id = tela.escolherConc();
		for(Concessionaria concessionaria : concessionarias) {
			if(concessionaria.getId() == id) {
				tela.remove(concessionaria);
				concessionarias.remove(concessionaria);
				break;
			}
		}
	}
	
	public void listar() {
		tela.list(concessionarias);
	}

	public void edit() {
		int id = tela.escolherConc();
		for(Concessionaria concessionaria : concessionarias) {
			if(concessionaria.getId() == id) {
				tela.edit(concessionaria);
				break;
			}
		}
	}
	
	public Concessionaria getConcessionatia() {
		int id = tela.escolherConc();
		for(Concessionaria concessionaria : concessionarias) {
			if(concessionaria.getId() == id) {
				return concessionaria;
			}
		}
		return null;
	}
	
	public void addMotorista(Concessionaria concessionaria ,Funcionario funcionario) {
		concessionaria.addFuncionario(funcionario);
	}
	

	
	//metodo para return a concessionaria e ai faz as operacoes de crud no ctlOnibus
	
	//TODO mostrar a lista de onibus da concessionria escolida
	//TODO mostrar a lista de funcionarios da concessionaria escolida
	//TODO mostrar a lista de linhas da concessionaria escolida
	
	
}
