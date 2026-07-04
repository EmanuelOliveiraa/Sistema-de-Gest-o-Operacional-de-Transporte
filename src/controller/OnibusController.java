package controller;

import java.util.ArrayList;
import java.util.List;

import entity.Onibus;

public class OnibusController {
	
	
	
	private List<Onibus> frota = new ArrayList<>();
	private Onibus onibus = new Onibus();
	
	public void cadastrarOnibus(Onibus onibus) {
		frota.add(onibus);
		this.onibus = onibus;
	}
	public Onibus getOnibus(){
		return onibus;
	}


}
