package it.uniroma3.diadia.giocatore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import it.uniroma3.diadia.Configuratore;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Borsa {
	private Map<String, Attrezzo> attrezzi;
	private int pesoMax;

	public Borsa() {
	    this(Configuratore.getPesoMaxBorsa());
	}
	

	public Borsa(int pesoMax) {
		this.pesoMax = pesoMax;
		this.attrezzi = new HashMap<>();
	}

	public boolean addAttrezzo(Attrezzo attrezzo) {
		if (attrezzo == null || this.getPeso() + attrezzo.getPeso() > this.getPesoMax())
			return false;
		
		this.attrezzi.put(attrezzo.getNome(), attrezzo);
		return true;
	}

	public int getPesoMax() {
		return pesoMax;
	}

	public Attrezzo getAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.get(nomeAttrezzo);
	}

	public int getPeso() {
		int peso = 0;
		for (Attrezzo a : this.attrezzi.values())
			peso += a.getPeso();
		return peso;
	}

	public boolean isEmpty() {
		return this.attrezzi.isEmpty();
	}

	public boolean hasAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.containsKey(nomeAttrezzo);
	}

	public Attrezzo removeAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.remove(nomeAttrezzo);
	}

	public List<Attrezzo> getContenutoOrdinatoPerPeso() {
		List<Attrezzo> ordinata = new ArrayList<>(this.attrezzi.values());
		Collections.sort(ordinata, new Comparator<Attrezzo>() {
			@Override
			public int compare(Attrezzo a1, Attrezzo a2) {
				int cmp = a1.getPeso() - a2.getPeso();
				if (cmp != 0) return cmp;
				return a1.getNome().compareTo(a2.getNome());
			}
		});
		return ordinata;
	}

	public SortedSet<Attrezzo> getContenutoOrdinatoPerNome() {
		SortedSet<Attrezzo> ordinata = new TreeSet<>(new Comparator<Attrezzo>() {
			@Override
			public int compare(Attrezzo a1, Attrezzo a2) {
				return a1.getNome().compareTo(a2.getNome());
			}
		});
		ordinata.addAll(this.attrezzi.values());
		return ordinata;
	}

	public Map<Integer, Set<Attrezzo>> getContenutoRaggruppatoPerPeso() {
		Map<Integer, Set<Attrezzo>> raggruppato = new HashMap<>();
		for (Attrezzo a : this.attrezzi.values()) {
			int peso = a.getPeso();
			if (!raggruppato.containsKey(peso)) {
				raggruppato.put(peso, new HashSet<>());
			}
			raggruppato.get(peso).add(a);
		}
		return raggruppato;
	}

	public SortedSet<Attrezzo> getSortedSetOrdinatoPerPeso() {
		SortedSet<Attrezzo> ordinata = new TreeSet<>(new Comparator<Attrezzo>() {
			@Override
			public int compare(Attrezzo a1, Attrezzo a2) {
				int cmp = a1.getPeso() - a2.getPeso();
				if (cmp != 0) return cmp;
				return a1.getNome().compareTo(a2.getNome());
			}
		});
		ordinata.addAll(this.attrezzi.values());
		return ordinata;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		if (this.isEmpty()) {
			sb.append("Borsa vuota");
		} else {
			sb.append("Contenuto borsa (").append(this.getPeso()).append("kg/").append(this.getPesoMax()).append("kg): ");
			for (Attrezzo a : this.attrezzi.values()) {
				sb.append(a.toString()).append(" ");
			}
		}
		return sb.toString();
	}
}