package test_diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.uniroma3.diadia.comandi.Comando;
import it.uniroma3.diadia.comandi.FabbricaComandiIntrospettiva;
import it.uniroma3.diadia.comandi.FabbricaDiComandi;

class FabbricaComandiIntrospettivaTest {

    private FabbricaComandiIntrospettiva fabbrica;

    @BeforeEach
    void setUp() {
        this.fabbrica = new FabbricaComandiIntrospettiva();
    }

    @Test
    void testCostruisciComandoVaiValido() {
        Comando cmd = fabbrica.costruisciComando("vai nord");
        assertNotNull(cmd);
        assertEquals("vai", cmd.getNome());
        assertEquals("nord", cmd.getParametro());
    }

    @Test
    void testCostruisciComandoGuardaSenzaParametro() {
        Comando cmd = fabbrica.costruisciComando("guarda");
        assertNotNull(cmd);
        assertEquals("guarda", cmd.getNome());
        assertNull(cmd.getParametro());
    }

    @Test
    void testCostruisciComandoInesistenteRestituisceNonValido() {
        // "salta" cercherà ComandoSalta che non esiste nel progetto
        Comando cmd = fabbrica.costruisciComando("salta");
        assertNotNull(cmd);
        assertEquals("non_valido", cmd.getNome());
    }

    @Test
    void testCostruisciComandoCasoLimiteStringaVuota() {
        Comando cmd = fabbrica.costruisciComando("");
        assertNotNull(cmd);
        assertEquals("non_valido", cmd.getNome());
    }

    @Test
    void testCostruisciComandoCasoLimiteNull() {
        Comando cmd = fabbrica.costruisciComando(null);
        assertNotNull(cmd);
        assertEquals("non_valido", cmd.getNome());
    }
}