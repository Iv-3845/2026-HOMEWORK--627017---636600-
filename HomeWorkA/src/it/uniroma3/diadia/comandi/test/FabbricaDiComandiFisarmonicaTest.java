package it.uniroma3.diadia.comandi.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.comandi.*;

/**
 * Test per l'Esercizio 2 dell'Homework B.
 * Come indicato dal PDF, i test si limitano a verificare il corretto 
 * riconoscimento di nome e parametro dei comandi.
 */
class FabbricaDiComandiFisarmonicaTest {

    private FabbricaDiComandi fabbrica;

    @BeforeEach
    void setUp() {
        fabbrica = new FabbricaDiComandiFisarmonica();
    }

    @Test
    void testRiconoscimentoVaiConParametro() {
        Comando cmd = fabbrica.costruisciComando("vai nord");
        assertEquals("vai", cmd.getNome());
        assertEquals("nord", cmd.getParametro());
    }

    @Test
    void testRiconoscimentoVaiSenzaParametro() {
        Comando cmd = fabbrica.costruisciComando("vai");
        assertEquals("vai", cmd.getNome());
        assertNull(cmd.getParametro());
    }

    @Test
    void testRiconoscimentoAiuto() {
        Comando cmd = fabbrica.costruisciComando("aiuto");
        assertEquals("aiuto", cmd.getNome());
        assertNull(cmd.getParametro());
    }

    @Test
    void testRiconoscimentoFine() {
        Comando cmd = fabbrica.costruisciComando("fine");
        assertEquals("fine", cmd.getNome());
        assertNull(cmd.getParametro());
    }

    @Test
    void testRiconoscimentoPrendi() {
        Comando cmd = fabbrica.costruisciComando("prendi lanterna");
        assertEquals("prendi", cmd.getNome());
        assertEquals("lanterna", cmd.getParametro());
    }

    @Test
    void testRiconoscimentoPosa() {
        Comando cmd = fabbrica.costruisciComando("posa osso");
        assertEquals("posa", cmd.getNome());
        assertEquals("osso", cmd.getParametro());
    }

    @Test
    void testRiconoscimentoGuarda() {
        Comando cmd = fabbrica.costruisciComando("guarda");
        assertEquals("guarda", cmd.getNome());
        assertNull(cmd.getParametro());
    }

    @Test
    void testRiconoscimentoComandoNonValido() {
        Comando cmd = fabbrica.costruisciComando("salta");
        assertEquals("non_valido", cmd.getNome());
        assertNull(cmd.getParametro());
    }

    @Test
    void testInputVuotoENull() {
        Comando cmdVuoto = fabbrica.costruisciComando("");
        Comando cmdNull = fabbrica.costruisciComando(null);
        
        assertNotNull(cmdVuoto);
        assertNotNull(cmdNull);
        assertEquals("non_valido", cmdVuoto.getNome());
        assertEquals("non_valido", cmdNull.getNome());
    }

    @Test
    void testSpaziMultipliGestitiCorrettamente() {
        Comando cmd = fabbrica.costruisciComando("  vai   est  ");
        assertEquals("vai", cmd.getNome());
        assertEquals("est", cmd.getParametro());
    }
}