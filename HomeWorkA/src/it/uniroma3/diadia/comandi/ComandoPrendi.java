package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoPrendi extends AbstractComando {
	
    @Override
    public void esegui(Partita partita, IO io) {
        if (this.getParametro() == null) {
            io.mostraMessaggio("Cosa vuoi prendere?");
            return;
        }
        Stanza stanza = partita.getStanzaCorrente();
        Attrezzo attrezzo = stanza.getAttrezzo(this.getParametro());
        
        if (attrezzo != null) {
            if (partita.getGiocatore().getBorsa().addAttrezzo(attrezzo)) {
                stanza.removeAttrezzo(this.getParametro());
                io.mostraMessaggio("Hai preso: " + this.getParametro());
            } else {
                io.mostraMessaggio("Borsa troppo piena o troppo pesante!");
            }
        } else {
            io.mostraMessaggio("L'attrezzo " + this.getParametro() + " non è in questa stanza.");
        }
        io.mostraMessaggio(partita.getGiocatore().getBorsa().toString());
    }
}