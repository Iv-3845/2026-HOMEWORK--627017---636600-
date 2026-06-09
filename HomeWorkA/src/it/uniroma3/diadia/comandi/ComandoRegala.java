package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class ComandoRegala extends AbstractComando {

    @Override
    public void esegui(Partita partita, IO io) {
        String nomeAttrezzo = this.getParametro();
        if (nomeAttrezzo == null) {
            io.mostraMessaggio("Cosa vuoi regalare?");
            return;
        }

        AbstractPersonaggio personaggio = partita.getStanzaCorrente().getPersonaggio();
        if (personaggio == null) {
            io.mostraMessaggio("Non c'è nessuno in questa stanza a cui fare un regalo.");
            return;
        }

        Attrezzo attrezzo = partita.getGiocatore().getBorsa().getAttrezzo(nomeAttrezzo);
        if (attrezzo == null) {
            io.mostraMessaggio("Non hai questo attrezzo nella borsa.");
            return;
        }

        partita.getGiocatore().getBorsa().removeAttrezzo(nomeAttrezzo);
        String feedback = personaggio.riceviRegalo(attrezzo, partita);
        io.mostraMessaggio(feedback);
    }
}