package it.uniroma3.diadia.ambienti.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.StringReader;
import it.uniroma3.diadia.ambienti.CaricatoreLabirinto;
import it.uniroma3.diadia.ambienti.CaricatoreLabirinto.FormatoFileNonValidoException;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Direzione;

class CaricatoreLabirintoTest {

    @Test
    void testCaricamentoMonolocale() throws FormatoFileNonValidoException {
        String specifica = 
                "Stanze:\n" +
                "Atrio\n" +
                "Estremi:\n" +
                "Atrio\n" +
                "Atrio\n";
        
        CaricatoreLabirinto cl = new CaricatoreLabirinto(new StringReader(specifica));
        Labirinto l = cl.carica();
        
        assertNotNull(l.getEntrata());
        assertEquals("Atrio", l.getEntrata().getNome());
        assertEquals("Atrio", l.getUscita().getNome());
    }

    @Test
    void testCaricamentoBilocaleConAttrezzoEUscita() throws FormatoFileNonValidoException {
        String specifica = 
                "Stanze:\n" +
                "Atrio\n" +
                "Biblioteca\n" +
                "Estremi:\n" +
                "Atrio\n" +
                "Biblioteca\n" +
                "Attrezzi:\n" +
                "bastone 2 Atrio\n" +
                "Uscite:\n" +
                "Atrio nord Biblioteca\n";
        
        CaricatoreLabirinto cl = new CaricatoreLabirinto(new StringReader(specifica));
        Labirinto l = cl.carica();
        
        assertEquals("Atrio", l.getEntrata().getNome());
        assertEquals("Biblioteca", l.getUscita().getNome());
        assertTrue(l.getEntrata().hasAttrezzo("bastone"));
        assertEquals("Biblioteca", l.getEntrata().getStanzaAdiacente(Direzione.NORD).getNome());
    }

    @Test
    void testFormatoFileNonValidoMancanoEstremi() {
        String specifica = 
                "Stanze:\n" +
                "Atrio\n";
        
        CaricatoreLabirinto cl = new CaricatoreLabirinto(new StringReader(specifica));
        assertThrows(FormatoFileNonValidoException.class, () -> {
            cl.carica();
        });
    }
}