package it.uniroma3.diadia.giocatore;

import it.uniroma3.diadia.Configuratore;

public class Giocatore {
    private int cfu;
    private Borsa borsa;

    public Giocatore() {
        try {
            this.cfu = Configuratore.getCfuIniziali();
            this.borsa = new Borsa(Configuratore.getPesoMaxBorsa());
        } catch(Exception e) {
            this.cfu = 20;
            this.borsa = new Borsa(10);
        }
    }

    public int getCfu() {
        return this.cfu;
    }

    public void setCfu(int cfu) {
        this.cfu = cfu;
    }

    public Borsa getBorsa() {
        return this.borsa;
    }
}