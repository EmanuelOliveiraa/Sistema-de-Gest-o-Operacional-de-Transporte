package controller;

import java.util.ArrayList;
import java.util.List;

import entity.Concessionaria;
import entity.Motorista;
import entity.Onibus;

public class ConcessionariaController {
	private List<Concessionaria> concessionarias = new ArrayList<>();
	
	public void add(Concessionaria concessionaria) {
		concessionarias.add(concessionaria);
	}
	
	public void remove(Concessionaria concessionaria) {
		concessionarias.remove(concessionaria);
	}

	public List<Concessionaria> getList() {
		return concessionarias;
	}
	public Concessionaria get(int id) {
		for(Concessionaria concessionaria : concessionarias) {
			if(concessionaria.getId() == id) {
				return concessionaria;
			}
		}
		return null;
	}
	
	
	public void addOnibus(Concessionaria concessionaria,Onibus onibus) {
		onibus.setConcessionaria(concessionaria);
		concessionaria.addFrota(onibus);
	}
	public void addMotorista(Concessionaria concessionaria ,Motorista motorista) {
		concessionaria.addFuncionario(motorista);
	}
	
	
	
}
