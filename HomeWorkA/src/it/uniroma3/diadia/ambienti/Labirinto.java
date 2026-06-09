package it.uniroma3.diadia.ambienti;

import java.util.HashMap;
import java.util.Map;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class Labirinto {

    private Stanza stanzaIniziale;
    private Stanza stanzaVincente;

    private Labirinto() {}

    public static LabirintoBuilder newBuilder() {
        return new LabirintoBuilder();
    }

    public Stanza getEntrata() {
        return this.stanzaIniziale;
    }

    public Stanza getUscita() {
        return this.stanzaVincente;
    }

    public static class LabirintoBuilder {
        private Labirinto labirinto;
        private Map<String, Stanza> mappaStanze;
        private Stanza ultimaStanzaAggiunta;

        public LabirintoBuilder() {
            this.labirinto = new Labirinto();
            this.mappaStanze = new HashMap<>();
        }

        public LabirintoBuilder addStanza(Stanza stanza) {
            this.mappaStanze.put(stanza.getNome(), stanza);
            this.ultimaStanzaAggiunta = stanza;
            return this;
        }

        public LabirintoBuilder addStanzaIniziale(String nome) {
            Stanza s = this.mappaStanze.get(nome);
            if (s == null) {
                s = new Stanza(nome);
                this.mappaStanze.put(nome, s);
            }
            this.labirinto.stanzaIniziale = s;
            this.ultimaStanzaAggiunta = s;
            return this;
        }

        public LabirintoBuilder addStanzaVincente(String nome) {
            Stanza s = this.mappaStanze.get(nome);
            if (s == null) {
                s = new Stanza(nome);
                this.mappaStanze.put(nome, s);
            }
            this.labirinto.stanzaVincente = s;
            this.ultimaStanzaAggiunta = s;
            return this;
        }

        public LabirintoBuilder addStanzaBuia(String nome, String luce) {
            Stanza s = new StanzaBuia(nome, luce);
            this.mappaStanze.put(nome, s);
            this.ultimaStanzaAggiunta = s;
            return this;
        }

        public LabirintoBuilder addStanzaBloccata(String nome, String dir, String chiave) {
            Stanza s = new StanzaBloccata(nome, dir, chiave);
            this.mappaStanze.put(nome, s);
            this.ultimaStanzaAggiunta = s;
            return this;
        }

        public LabirintoBuilder addStanzaMagica(String nome, int soglia) {
            Stanza s = new StanzaMagica(nome, soglia);
            this.mappaStanze.put(nome, s);
            this.ultimaStanzaAggiunta = s;
            return this;
        }

        public LabirintoBuilder addAdiacenza(String corrente, String adiacente, Direzione dir) {
            Stanza c = this.mappaStanze.get(corrente);
            Stanza a = this.mappaStanze.get(adiacente);
            if (c != null && a != null) {
                c.impostaStanzaAdiacente(dir, a);
            }
            return this;
        }

        public LabirintoBuilder addAttrezzoAStanza(String nomeStanza, String nomeAttrezzo, int peso) {
            Stanza s = this.mappaStanze.get(nomeStanza);
            if (s != null) {
                s.addAttrezzo(new Attrezzo(nomeAttrezzo, peso));
            }
            return this;
        }

        public LabirintoBuilder addAttrezzo(String nomeAttrezzo, int peso) {
            if (this.ultimaStanzaAggiunta != null) {
                this.ultimaStanzaAggiunta.addAttrezzo(new Attrezzo(nomeAttrezzo, peso));
            }
            return this;
        }

        public LabirintoBuilder addPersonaggioAStanza(String nomeStanza, AbstractPersonaggio p) {
            Stanza s = this.mappaStanze.get(nomeStanza);
            if (s != null) {
                s.setPersonaggio(p);
            }
            return this;
        }

        public Labirinto getLabirinto() {
            return this.labirinto;
        }
    }
}