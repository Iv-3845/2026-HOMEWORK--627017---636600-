package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Mago extends AbstractPersonaggio {

    private Attrezzo attrezzoMagico;

    public Mago(String nome, String presentazione, Attrezzo attrezzoMagico) {
        super(nome, presentazione);
        this.attrezzoMagico = attrezzoMagico;
    }

    @Override
    public String interagisci(Partita partita) {
        if (this.attrezzoMagico != null) {
            partita.getStanzaCorrente().addAttrezzo(this.attrezzoMagico);
            Attrezzo regalato = this.attrezzoMagico;
            this.attrezzoMagico = null;
            return "Tieni un dono: " + regalato.getNome();
        }
        return "Non ho più poteri per oggi!";
    }

    @Override
    public String riceviRegalo(Attrezzo attrezzo, Partita partita) {
        if (attrezzo == null) return "Cosa vuoi regalarmi?";
        int nuovoPeso = attrezzo.getPeso() / 2;
        Attrezzo modificato = new Attrezzo(attrezzo.getNome(), nuovoPeso);
        partita.getStanzaCorrente().addAttrezzo(modificato);
        return "Abracadabra! Il tuo regalo ora pesa la metà ed è a terra!";
    }
}