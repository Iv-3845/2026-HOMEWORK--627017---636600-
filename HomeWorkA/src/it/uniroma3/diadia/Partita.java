package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.giocatore.Giocatore;

public class Partita {

    private Labirinto labirinto;
    private Giocatore giocatore;
    private Stanza stanzaCorrente;
    private boolean finita;

    public Partita(Labirinto labirinto) {
        this.labirinto = labirinto;
        this.giocatore = new Giocatore();
        this.stanzaCorrente = this.labirinto.getEntrata();
        this.finita = false;
    }

    public Stanza getStanzaCorrente() {
        return this.stanzaCorrente;
    }

    public void setStanzaCorrente(Stanza stanzaCorrente) {
        this.stanzaCorrente = stanzaCorrente;
    }

    public boolean vinta() {
        return this.stanzaCorrente == this.labirinto.getUscita();
    }

    public boolean isFinita() {
        return this.finita || vinta() || (this.giocatore.getCfu() <= 0);
    }

    public void setFinita() {
        this.finita = true;
    }

    public int getCfu() {
        return this.giocatore.getCfu();
    }

    public void setCfu(int cfu) {
        this.giocatore.setCfu(cfu);
    }

    public Giocatore getGiocatore() {
        return this.giocatore;
    }
}