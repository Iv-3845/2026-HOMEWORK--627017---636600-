package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Strega extends AbstractPersonaggio {

    public Strega(String nome, String presentazione) {
        super(nome, presentazione);
    }

    @Override
    public String interagisci(Partita partita) {
        Stanza corrente = partita.getStanzaCorrente();
        Stanza destinazione = null;
        
        if (this.isSalutato()) {
            int maxAttrezzi = -1;
            for (Direzione dir : corrente.getDirezioni()) {
                Stanza adj = corrente.getStanzaAdiacente(dir);
                if (adj != null && adj.getAttrezzi().size() > maxAttrezzi) {
                    maxAttrezzi = adj.getAttrezzi().size();
                    destinazione = adj;
                }
            }
        } else {
            int minAttrezzi = Integer.MAX_VALUE;
            for (Direzione dir : corrente.getDirezioni()) {
                Stanza adj = corrente.getStanzaAdiacente(dir);
                if (adj != null && adj.getAttrezzi().size() < minAttrezzi) {
                    minAttrezzi = adj.getAttrezzi().size();
                    destinazione = adj;
                }
            }
        }
        
        if (destinazione != null) {
            partita.setStanzaCorrente(destinazione);
            return "IHIHIHIH! La strega lancia un incantesimo e ti teletrasporta!";
        }
        return "Non posso muoverti da qui!";
    }

    @Override
    public String riceviRegalo(Attrezzo attrezzo, Partita partita) {
        return "IHIHIHIH! Grazie del regalo! *La strega lo intasca e ride malefica*";
    }
}