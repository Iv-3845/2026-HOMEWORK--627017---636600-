package it.uniroma3.diadia.comandi.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.comandi.ComandoPosa;
import it.uniroma3.diadia.ambienti.Labirinto;
import java.util.ArrayList;
import java.util.List;

class ComandoPosaTest {
    private ComandoPosa comando;
    private Partita partita;
    private IOConsoleStub ioStub;

    @BeforeEach
    void setUp() {
        comando = new ComandoPosa();
        Labirinto labirinto = Labirinto.newBuilder()
                .addStanzaIniziale("Atrio")
                .addStanzaVincente("Biblioteca")
                .getLabirinto();
        partita = new Partita(labirinto);
        ioStub = new IOConsoleStub();
    }

    @Test
    void testPosaSenzaParametro() {
        comando.esegui(partita, ioStub);
        assertTrue(ioStub.contieneTesto("Cosa vuoi posare?"));
    }

    @Test
    void testPosaAttrezzoInBorsa() {
        Attrezzo libro = new Attrezzo("libro", 1);
        partita.getGiocatore().getBorsa().addAttrezzo(libro);
        comando.setParametro("libro");
        comando.esegui(partita, ioStub);
        assertFalse(partita.getGiocatore().getBorsa().hasAttrezzo("libro"));
        assertNotNull(partita.getStanzaCorrente().getAttrezzo("libro"));
    }

    @Test
    void testPosaAttrezzoNonInBorsa() {
        comando.setParametro("martello");
        comando.esegui(partita, ioStub);
        assertTrue(ioStub.contieneTesto("Non hai"));
    }

    static class IOConsoleStub implements IO {
        private List<String> messaggi = new ArrayList<>();
        @Override public void mostraMessaggio(String m) { messaggi.add(m); }
        @Override public String leggiRiga() { return ""; }
        public boolean contieneTesto(String t) {
            for (String m : messaggi) { if (m.contains(t)) return true; }
            return false;
        }
    }
}