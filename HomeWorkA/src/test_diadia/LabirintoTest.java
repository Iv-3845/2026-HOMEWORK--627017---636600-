package test_diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.ambienti.Labirinto;

public class LabirintoTest {

    private Labirinto labirinto;

    @BeforeEach
    public void setUp() {
        this.labirinto = Labirinto.newBuilder()
                .addStanzaIniziale("Atrio")
                .addStanzaVincente("Biblioteca")
                .getLabirinto();
    }

    @Test
    public void testGetEntrata() {
        assertNotNull(this.labirinto.getEntrata());
        assertEquals("Atrio", this.labirinto.getEntrata().getNome());
    }

    @Test
    public void testGetUscita() {
        assertNotNull(this.labirinto.getUscita());
        assertEquals("Biblioteca", this.labirinto.getUscita().getNome());
    }
}