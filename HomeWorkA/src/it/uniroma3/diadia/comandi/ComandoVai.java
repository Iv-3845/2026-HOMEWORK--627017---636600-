package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.ambienti.Stanza;

public class ComandoVai extends AbstractComando {

    @Override
    public void esegui(Partita partita, IO io) {
        if (this.getParametro() == null) {
            io.mostraMessaggio("Dove vuoi andare? Specifica una direzione (NORD, SUD, EST, OVEST).");
            return;
        }
        
        Direzione direzione = Direzione.dallStringa(this.getParametro());
        if (direzione == null) {
            io.mostraMessaggio("Direzione non valida.");
            return;
        }
        
        Stanza stanzaCorrente = partita.getStanzaCorrente();
        Stanza prossimaStanza = stanzaCorrente.getStanzaAdiacente(direzione);
        
        if (prossimaStanza == null) {
            io.mostraMessaggio("Non c'è nessuna porta in quella direzione!");
        } else {
            partita.setStanzaCorrente(prossimaStanza);
            partita.getGiocatore().setCfu(partita.getGiocatore().getCfu() - 1);
            io.mostraMessaggio(partita.getStanzaCorrente().getDescrizione());
        }
    }
}