package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class ComandoSaluta extends AbstractComando {

    @Override
    public void esegui(Partita partita, IO io) {
        AbstractPersonaggio personaggio = partita.getStanzaCorrente().getPersonaggio();
        if (personaggio != null) {
            String risposta = personaggio.saluta();
            io.mostraMessaggio(risposta);
        } else {
            io.mostraMessaggio("Non c'è nessuno qui da salutare.");
        }
    }
}