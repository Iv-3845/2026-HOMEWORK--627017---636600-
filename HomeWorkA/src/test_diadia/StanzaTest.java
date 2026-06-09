package test_diadia;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.ambienti.Direzione;

public class StanzaTest {
	private Stanza stanza;

	@BeforeEach
	void setUp() {
		this.stanza = new Stanza("Laboratorio");
	}

	@Test
	void testHasAttrezzo_True() {
		Attrezzo martello = new Attrezzo("Martello", 2);
		this.stanza.addAttrezzo(martello);
		assertTrue(this.stanza.hasAttrezzo("Martello"), "L'attrezzo deve essere presente");
	}

	@Test
	void testHasAttrezzo_False() {
		assertFalse(this.stanza.hasAttrezzo("Mannaia"), "L'attrezzo non deve essere presente");
	}

	@Test
	void testHasAttrezzo_StanzaVuota() {
		assertFalse(this.stanza.hasAttrezzo("nulla"));
	}

	@Test
	void getStanzaAdiacente_Esiste() {
		Stanza adiacente = new Stanza("Ripostiglio");
		this.stanza.impostaStanzaAdiacente(Direzione.NORD, adiacente);
		assertSame(adiacente, this.stanza.getStanzaAdiacente(Direzione.NORD), "Dovrebbe restituire la stanza impostata su nord");
	}

	@Test
	void getStanzaAdiacente_NonEsiste() {
		assertNull(this.stanza.getStanzaAdiacente(Direzione.SUD), "In una direzione vuota dovrebbe restituire null");
	}

	@Test
	void getStanzaAdiacente_CambioStanza() {
		Stanza s1 = new Stanza("Stanza 1");
		Stanza s2 = new Stanza("Stanza 2");
		
		this.stanza.impostaStanzaAdiacente(Direzione.NORD, s1);
		this.stanza.impostaStanzaAdiacente(Direzione.NORD, s2);
		
		assertEquals(s2, this.stanza.getStanzaAdiacente(Direzione.NORD), "A nord dovrebbe esserci l'ultima stanza inserita");
	}
}