package test_diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Direzione;

class LabirintoBuilderTest {

    @Test
    void testLabirintoMonolocale() {
        Labirinto monolocale = Labirinto.newBuilder()
                .addStanzaIniziale("salotto")
                .addStanzaVincente("salotto")
                .getLabirinto();

        assertNotNull(monolocale.getEntrata());
        assertNotNull(monolocale.getUscita());
        assertEquals("salotto", monolocale.getEntrata().getNome());
    }

    @Test
    void testLabirintoBilocaleConAttrezzo() {
        Labirinto bilocale = Labirinto.newBuilder()
                .addStanzaIniziale("salotto")
                .addStanzaVincente("camera")
                .addAdiacenza("salotto", "camera", Direzione.NORD)
                .getLabirinto();

        assertEquals("salotto", bilocale.getEntrata().getNome());
        assertEquals("camera", bilocale.getUscita().getNome());
    }
}