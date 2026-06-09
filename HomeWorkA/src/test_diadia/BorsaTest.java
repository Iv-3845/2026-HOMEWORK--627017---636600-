package test_diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;

class BorsaTest {
    private Borsa borsa;

    @BeforeEach
    void setUp() {
        this.borsa = new Borsa();
    }

    @Test
    void testAddAttrezzo_Successo() {
        Attrezzo libro = new Attrezzo("Libro", 2);
        assertTrue(this.borsa.addAttrezzo(libro), "L'attrezzo dovrebbe essere aggiunto correttamente");
        assertTrue(this.borsa.hasAttrezzo("Libro"), "La borsa dovrebbe contenere il libro");
    }

    @Test
    void testAddAttrezzo_TroppoPesante() {
        Attrezzo incudine = new Attrezzo("Incudine", 11);
        assertFalse(this.borsa.addAttrezzo(incudine), "Non dovrebbe aggiungere un oggetto oltre i 10kg");
    }

    @Test
    void testRemoveAttrezzo_Esistente() {
        Attrezzo chiave = new Attrezzo("Chiave", 1);
        this.borsa.addAttrezzo(chiave);
        assertNotNull(this.borsa.removeAttrezzo("Chiave"));
        assertFalse(this.borsa.hasAttrezzo("Chiave"));
    }

    // ================= TEST ESERCIZIO 5 (STRUTTURE DATI E ORDINAMENTI) =================

    @Test
    void testGetContenutoOrdinatoPerPeso() {
        Attrezzo piuma = new Attrezzo("piuma", 1);
        Attrezzo libro = new Attrezzo("libro", 3);
        Attrezzo sasso = new Attrezzo("sasso", 2);
        this.borsa.addAttrezzo(libro);
        this.borsa.addAttrezzo(piuma);
        this.borsa.addAttrezzo(sasso);

        List<Attrezzo> res = this.borsa.getContenutoOrdinatoPerPeso();
        assertEquals("piuma", res.get(0).getNome());
        assertEquals("sasso", res.get(1).getNome());
        assertEquals("libro", res.get(2).getNome());
    }

    @Test
    void testGetContenutoOrdinatoPerNome() {
        Attrezzo zaffiro = new Attrezzo("zaffiro", 4);
        Attrezzo ambra = new Attrezzo("ambra", 2);
        this.borsa.addAttrezzo(zaffiro);
        this.borsa.addAttrezzo(ambra);

        SortedSet<Attrezzo> res = this.borsa.getContenutoOrdinatoPerNome();
        assertEquals("ambra", res.first().getNome());
        assertEquals("zaffiro", res.last().getNome());
    }

    @Test
    void testGetContenutoRaggruppatoPerPeso() {
        Attrezzo a1 = new Attrezzo("a1", 2);
        Attrezzo a2 = new Attrezzo("a2", 2);
        Attrezzo b1 = new Attrezzo("b1", 5);
        this.borsa.addAttrezzo(a1);
        this.borsa.addAttrezzo(a2);
        this.borsa.addAttrezzo(b1);

        Map<Integer, Set<Attrezzo>> res = this.borsa.getContenutoRaggruppatoPerPeso();
        assertEquals(2, res.get(2).size());
        assertEquals(1, res.get(5).size());
    }

    @Test
    void testGetSortedSetOrdinatoPerPesoStessoPesoNomeDiverso() {
        Attrezzo matita = new Attrezzo("matita", 2);
        Attrezzo gomma = new Attrezzo("gomma", 2);
        this.borsa.addAttrezzo(matita);
        this.borsa.addAttrezzo(gomma);

        SortedSet<Attrezzo> res = this.borsa.getSortedSetOrdinatoPerPeso();
        assertEquals(2, res.size());
        assertEquals("gomma", res.first().getNome());
        assertEquals("matita", res.last().getNome());
    }
}