package test_diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;

class PartitaTest {

    private Partita partita;
    private Stanza stanzaVincente;

    @BeforeEach
    void setUp() {
        this.stanzaVincente = new Stanza("Biblioteca");
        Labirinto labirinto = Labirinto.newBuilder()
                .addStanzaIniziale("Atrio")
                .addStanzaVincente("Biblioteca")
                .getLabirinto();
        this.partita = new Partita(labirinto);
    }

    @Test
    void testVinta_InizioPartita() {
        assertFalse(this.partita.vinta());
    }

    @Test
    void testVinta_StanzaVincente() {
        this.partita.setStanzaCorrente(this.stanzaVincente);
        assertTrue(this.partita.vinta());
    }

    @Test
    void testIsFinita_Vittoria() {
        this.partita.setStanzaCorrente(this.stanzaVincente);
        assertTrue(this.partita.isFinita());
    }

    @Test
    void testIsFinita_CfuEsauriti() {
        this.partita.getGiocatore().setCfu(0);
        assertTrue(this.partita.isFinita());
    }

    @Test
    void testIsFinita_InCorso() {
        assertFalse(this.partita.isFinita());
    }

    @Test
    void testGetGiocatore() {
        assertNotNull(this.partita.getGiocatore());
    }
}