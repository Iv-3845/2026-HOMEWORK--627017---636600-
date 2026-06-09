package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;

public class ComandoGuarda extends AbstractComando {

    @Override
    public void esegui(Partita partita, IO io) {
        StringBuilder sb = new StringBuilder();
        var borsa = partita.getGiocatore().getBorsa();
        sb.append("Stanza corrente: ").append(partita.getStanzaCorrente().getNome()).append("\n");
        sb.append("CFU rimasti: ").append(partita.getCfu()).append("\n");
        sb.append("Borsa: ").append(borsa.toString()).append("\n");
        sb.append("Borsa ordinata per peso: ").append(borsa.getContenutoOrdinatoPerPeso().toString()).append("\n");
        sb.append("Borsa ordinata per nome: ").append(borsa.getContenutoOrdinatoPerNome().toString()).append("\n");
        sb.append("Borsa raggruppata per peso: ").append(borsa.getContenutoRaggruppatoPerPeso().toString()).append("\n");
        sb.append(partita.getStanzaCorrente().getDescrizione());
        io.mostraMessaggio(sb.toString());
    }
}