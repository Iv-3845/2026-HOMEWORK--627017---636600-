package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;

public class ComandoAiuto extends AbstractComando {

    @Override
    public void esegui(Partita partita, IO io) {
        StringBuilder sb = new StringBuilder("Comandi disponibili: ");
        for (String cmd : AbstractComando.getElencoComandi()) {
            sb.append(cmd).append(" ");
        }
        io.mostraMessaggio(sb.toString());
    }
}