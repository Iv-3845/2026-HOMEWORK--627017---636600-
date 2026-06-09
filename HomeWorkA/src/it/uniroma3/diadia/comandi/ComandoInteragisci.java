package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class ComandoInteragisci extends AbstractComando {

    @Override
    public void esegui(Partita partita, IO io) {
        AbstractPersonaggio personaggio = partita.getStanzaCorrente().getPersonaggio();
        if (personaggio != null) {
            String msg = personaggio.interagisci(partita);
            io.mostraMessaggio(msg);
        } else {
            io.mostraMessaggio("Non c'è nessun personaggio con cui interagire.");
        }
    }
}