package controller;

import java.util.ArrayList;
import java.util.List;

import entity.Concessionaria;
import entity.Onibus;

public class ConcessionariaController {
	private List<Concessionaria> concessionarias = new ArrayList<>();
	
	public void cadastrarConcessionaria(Concessionaria concessionaria) {
		concessionarias.add(concessionaria);
	}
	
	public List<Concessionaria> getListConcessionaria() {
		return concessionarias;
	}
	public Concessionaria getConcessionaria(int id) {
		for(Concessionaria concessionaria : concessionarias) {
			if(concessionaria.getId() == id) {
				return concessionaria;
			}
		}
		return null;
	}
	public void setOnibus(Concessionaria concessionaria,Onibus onibus) {
		onibus.setConcessionaria(concessionaria);
		concessionaria.addFrota(onibus);
	}
	
	
	
}
