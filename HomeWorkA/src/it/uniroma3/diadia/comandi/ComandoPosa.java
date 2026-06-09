package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoPosa extends AbstractComando {

    @Override
    public void esegui(Partita partita, IO io) {
        if (this.getParametro() == null) {
            io.mostraMessaggio("Cosa vuoi posare?");
            return;
        }
        var borsa = partita.getGiocatore().getBorsa();
        Attrezzo attrezzo = borsa.getAttrezzo(this.getParametro());
        
        if (attrezzo != null) {
            if (partita.getStanzaCorrente().addAttrezzo(attrezzo)) {
                borsa.removeAttrezzo(this.getParametro());
                io.mostraMessaggio("Hai posato: " + this.getParametro());
            } else {
                io.mostraMessaggio("Non c'è più spazio nella stanza!");
            }
        } else {
            io.mostraMessaggio("Non hai " + this.getParametro() + " nella borsa.");
        }
        io.mostraMessaggio(partita.getStanzaCorrente().getDescrizione());
    }
}