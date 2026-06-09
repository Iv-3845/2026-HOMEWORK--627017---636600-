package it.uniroma3.diadia.comandi.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.comandi.*;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;

class AbstractComandoTest {

    // Sottoclasse stub per testare i metodi concreti della classe astratta
    private static class ConcreteComandoStub extends AbstractComando {
        @Override
        public void esegui(Partita partita, IO io) {}
    }

    @Test
    void testSetEGetParametro() {
        AbstractComando cmd = new ConcreteComandoStub();
        cmd.setParametro("oggetto");
        assertEquals("oggetto", cmd.getParametro());
    }

    @Test
    void testRegistrazioneAutomaticaComandi() {
        // Istanziamo un comando per assicurarci che sia registrato
        Comando aiuto = new ComandoAiuto();
        assertTrue(AbstractComando.getElencoComandi().contains("aiuto"));
    }
}