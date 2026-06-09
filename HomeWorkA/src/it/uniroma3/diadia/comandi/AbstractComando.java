package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;
import java.util.Set;
import java.util.TreeSet;

public abstract class AbstractComando implements Comando {

    private String parametro;
    private static final Set<String> NOMI_COMANDI = new TreeSet<>();

    public AbstractComando() {
        String nomeClasse = this.getClass().getSimpleName();
        if (nomeClasse.startsWith("Comando")) {
            String nomeComando = nomeClasse.substring("Comando".length()).toLowerCase();
            NOMI_COMANDI.add(nomeComando);
        }
    }

    @Override
    public abstract void esegui(Partita partita, IO io);

    @Override
    public void setParametro(String parametro) {
        this.parametro = parametro;
    }

    @Override
    public String getParametro() {
        return this.parametro;
    }

    @Override
    public String getNome() {
        String nomeClasse = this.getClass().getSimpleName();
        if (nomeClasse.startsWith("Comando")) {
            return nomeClasse.substring("Comando".length()).toLowerCase();
        }
        return "sconosciuto";
    }

    public static Set<String> getElencoComandi() {
        return NOMI_COMANDI;
    }
}