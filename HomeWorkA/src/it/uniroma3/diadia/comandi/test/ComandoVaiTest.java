package it.uniroma3.diadia.comandi.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.comandi.ComandoVai;
import java.util.ArrayList;
import java.util.List;

class ComandoVaiTest {

    @Test
    void testVaiInLabirintoMonolocaleSenzaUscite() {
        Labirinto monolocale = Labirinto.newBuilder()
                .addStanzaIniziale("salotto")
                .addStanzaVincente("salotto")
                .getLabirinto();

        Partita partita = new Partita(monolocale);
        ComandoVai vai = new ComandoVai();
        vai.setParametro("NORD");
        
        IOStub io = new IOStub();
        vai.esegui(partita, io);

        assertEquals("salotto", partita.getStanzaCorrente().getNome());
    }

    @Test
    void testVaiInLabirintoBilocaleDirezioneCorretta() {
        Labirinto bilocale = Labirinto.newBuilder()
                .addStanzaIniziale("salotto")
                .addStanzaVincente("camera")
                .addAdiacenza("salotto", "camera", Direzione.NORD)
                .getLabirinto();

        Partita partita = new Partita(bilocale);
        ComandoVai vai = new ComandoVai();
        vai.setParametro("NORD");

        IOStub io = new IOStub();
        vai.esegui(partita, io);

        assertEquals("camera", partita.getStanzaCorrente().getNome());
    }

    static class IOStub implements IO {
        private List<String> messaggi = new ArrayList<>();
        @Override public void mostraMessaggio(String msg) { this.messaggi.add(msg); }
        @Override public String leggiRiga() { return ""; }
    }
}