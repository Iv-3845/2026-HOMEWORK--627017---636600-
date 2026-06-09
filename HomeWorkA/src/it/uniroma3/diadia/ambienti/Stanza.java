package it.uniroma3.diadia.ambienti;

import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class Stanza {
	
    private String nome;
    private Map<String, Attrezzo> attrezzi;
    private Map<Direzione, Stanza> stanzeAdiacenti;
    private AbstractPersonaggio personaggio;

    public Stanza(String nome) {
        this.nome = nome;
        this.stanzeAdiacenti = new EnumMap<>(Direzione.class);
        this.attrezzi = new HashMap<>();
    }

    public void impostaStanzaAdiacente(Direzione direzione, Stanza stanza) {
        this.stanzeAdiacenti.put(direzione, stanza);
    }

    public Stanza getStanzaAdiacente(Direzione direzione) {
        return this.stanzeAdiacenti.get(direzione);
    }

    public String getNome() {
        return this.nome;
    }

    public String getDescrizione() {
        return this.toString();
    }

    public Collection<Attrezzo> getAttrezzi() {
        return this.attrezzi.values();
    }

    public boolean addAttrezzo(Attrezzo attrezzo) {
    	if (attrezzo != null) {
    		this.attrezzi.put(attrezzo.getNome(), attrezzo);
    		return true;
    	}
    	return false;
    }

	public boolean hasAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.containsKey(nomeAttrezzo);
	}

	public Attrezzo getAttrezzo(String nomeAttrezzo) {
		return this.attrezzi.get(nomeAttrezzo);	
	}

	public Attrezzo removeAttrezzo(String nomeAttrezzo) {
	    return this.attrezzi.remove(nomeAttrezzo);
	}

	public Set<Direzione> getDirezioni() {
	    return this.stanzeAdiacenti.keySet();
	}
	
	public void setPersonaggio(AbstractPersonaggio personaggio) {
	    this.personaggio = personaggio;
	}

	public AbstractPersonaggio getPersonaggio() {
	    return this.personaggio;
	}

	@Override
    public String toString() {
    	StringBuilder risultato = new StringBuilder();
    	risultato.append(this.nome);
    	risultato.append("\nUscite: ");
    	for (Direzione direzione : this.stanzeAdiacenti.keySet())
    		risultato.append(" ").append(direzione);
    	risultato.append("\nAttrezzi nella stanza: ");
    	for (Attrezzo attrezzo : this.attrezzi.values()) {
    		risultato.append(" ").append(attrezzo.toString());
    	}
    	
    	// AGGIUNGI QUESTO CONTROLLO:
    	if (this.personaggio != null) {
    		risultato.append("\nIn questa stanza c'è un personaggio: ").append(this.personaggio.getNome());
    	}
    	
    	return risultato.toString();
    }
}