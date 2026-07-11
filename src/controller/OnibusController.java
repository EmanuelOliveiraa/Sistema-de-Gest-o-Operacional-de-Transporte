package controller;

import java.util.ArrayList;
import java.util.List;

import entity.Concessionaria;
import entity.Onibus;

public class OnibusController {
	private List<Onibus> frota = new ArrayList<>();
	
	public void add(Onibus onibus) {
		frota.add(onibus);
	}
	
	public void remove(Onibus onibus) {
		frota.remove(onibus);
	}
	
	public List<Onibus> getList(){
		return frota;
	}
	public Onibus get(int id) {
		for(Onibus onibus : frota) {
			if(onibus.getId() == id) {
				return onibus;
			}
		}
		return null;
	}
	


}
