package it.uniroma3.diadia.ambienti.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.ambienti.StanzaMagica;
import it.uniroma3.diadia.attrezzi.Attrezzo;

class StanzaMagicaTest {

    @Test
    void testStanzaMagicaSottoSoglia() {
        StanzaMagica stanza = new StanzaMagica("Cripta", 1);
        Attrezzo chiave = new Attrezzo("chiave", 1);
        stanza.addAttrezzo(chiave);
        assertNotNull(stanza.getAttrezzo("chiave"));
        assertEquals("chiave", stanza.getAttrezzo("chiave").getNome());
    }

    @Test
    void testStanzaMagicaSopraSogliaModificaAttrezzo() {
        StanzaMagica stanza = new StanzaMagica("Cripta", 0);
        stanza.addAttrezzo(new Attrezzo("scudo", 2));
        assertNull(stanza.getAttrezzo("scudo"));
        assertNotNull(stanza.getAttrezzo("oducs"));
        assertEquals(4, stanza.getAttrezzo("oducs").getPeso());
    }
}