package it.uniroma3.diadia.comandi.test;

import it.uniroma3.diadia.comandi.*;
import it.uniroma3.diadia.attrezzi.*;
import it.uniroma3.diadia.giocatore.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.ambienti.Labirinto;
import java.util.ArrayList;
import java.util.List;

class ComandoPrendiTest {
    private ComandoPrendi comando;
    private Partita partita;
    private IOConsoleStub ioStub;

    @BeforeEach
    void setUp() {
        comando = new ComandoPrendi();
        Labirinto labirinto = Labirinto.newBuilder()
                .addStanzaIniziale("Atrio")
                .addStanzaVincente("Biblioteca")
                .getLabirinto();
        partita = new Partita(labirinto);
        ioStub = new IOConsoleStub();
    }

    @Test
    void testPrendiSenzaParametro() {
        comando.esegui(partita, ioStub);
        assertTrue(ioStub.contieneTesto("Cosa vuoi prendere?"));
    }

    @Test
    void testPrendiAttrezzoEsistente() {
        Attrezzo chiave = new Attrezzo("chiave", 1);
        partita.getStanzaCorrente().addAttrezzo(chiave);
        comando.setParametro("chiave");
        comando.esegui(partita, ioStub);
        assertTrue(partita.getGiocatore().getBorsa().hasAttrezzo("chiave"));
        assertNull(partita.getStanzaCorrente().getAttrezzo("chiave"));
        assertTrue(ioStub.contieneTesto("Hai preso: chiave"));
    }

    @Test
    void testPrendiAttrezzoNonEsistente() {
        comando.setParametro("spada");
        comando.esegui(partita, ioStub);
        assertTrue(ioStub.contieneTesto("non è in questa stanza"));
    }

    @Test
    void testPrendiBorsaPiena() {
        Borsa borsa = partita.getGiocatore().getBorsa();
        for (int i = 0; i < 10; i++) {
            borsa.addAttrezzo(new Attrezzo("peso" + i, 1));
        }
        Attrezzo pietra = new Attrezzo("pietra", 1);
        partita.getStanzaCorrente().addAttrezzo(pietra);
        comando.setParametro("pietra");
        comando.esegui(partita, ioStub);
        assertTrue(ioStub.contieneTesto("Borsa troppo piena"));
        assertNotNull(partita.getStanzaCorrente().getAttrezzo("pietra"));
    }

    @Test
    void testGetNome() {
        assertEquals("prendi", comando.getNome());
    }

    static class IOConsoleStub implements IO {
        private List<String> messaggi = new ArrayList<>();

        @Override
        public void mostraMessaggio(String messaggio) {
            messaggi.add(messaggio);
        }

        @Override
        public String leggiRiga() {
            return "";
        }

        public boolean contieneTesto(String testo) {
            for (String m : messaggi) {
                if (m.contains(testo)) return true;
            }
            return false;
        }
    }
}