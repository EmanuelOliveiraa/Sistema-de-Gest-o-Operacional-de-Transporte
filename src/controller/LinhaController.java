package controller;

import java.util.ArrayList;
import java.util.List;

import entity.Linha;

public class LinhaController {
	private List<Linha> linhas = new ArrayList<>();
	
	public void add(Linha linha) {
		linhas.add(linha);
	}

	public List<Linha> getList() {
		return linhas;
	}
	
	public void remove(Linha linha) {
		linhas.remove(linha);
	}
	public Linha getLinha(int id) {
		for(Linha linha : linhas) {
			if(linha.getId_linha() == id) {
				return linha;
			}
		}
		return null;
	}
}

