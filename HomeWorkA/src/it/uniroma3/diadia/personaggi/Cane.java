package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Cane extends AbstractPersonaggio {

    private static final String CIBO_PREFERITO = "osso";
    private Attrezzo attrezzoCustodito;

    public Cane(String nome, String presentazione, Attrezzo attrezzoCustodito) {
        super(nome, presentazione);
        this.attrezzoCustodito = attrezzoCustodito;
    }

    @Override
    public String interagisci(Partita partita) {
        partita.getGiocatore().setCfu(partita.getGiocatore().getCfu() - 1);
        return "WOF! Il cane ti ha morso! Perdi 1 CFU.";
    }

    @Override
    public String riceviRegalo(Attrezzo attrezzo, Partita partita) {
        if (attrezzo == null) return "Wof?";
        if (attrezzo.getNome().equals(CIBO_PREFERITO)) {
            if (this.attrezzoCustodito != null) {
                Attrezzo rilasciato = this.attrezzoCustodito;
                partita.getStanzaCorrente().addAttrezzo(rilasciato);
                this.attrezzoCustodito = null;
                return "GNAM! Il cane apprezza l'osso e lascia cadere a terra: " + rilasciato.getNome();
            }
            return "GNAM! Il cane ha mangiato l'osso con gusto.";
        } else {
            partita.getGiocatore().setCfu(partita.getGiocatore().getCfu() - 1);
            return "RINGHIO! Al cane non piace questo regalo! Ti morde: perdi 1 CFU.";
        }
    }
}