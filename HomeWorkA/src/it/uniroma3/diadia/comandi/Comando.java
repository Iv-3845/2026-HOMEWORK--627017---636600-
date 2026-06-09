package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;

public interface Comando {
    void setParametro(String parametro);
    String getNome();
    String getParametro();
    void esegui(Partita partita, IO io);
}