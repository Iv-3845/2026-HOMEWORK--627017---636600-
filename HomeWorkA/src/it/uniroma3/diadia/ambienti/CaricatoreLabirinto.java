package it.uniroma3.diadia.ambienti;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Scanner;
import it.uniroma3.diadia.personaggi.*;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class CaricatoreLabirinto {

    private Labirinto.LabirintoBuilder builder;
    private BufferedReader reader;

    public CaricatoreLabirinto(Reader reader) {
        this.reader = new BufferedReader(reader);
        this.builder = Labirinto.newBuilder();
    }

    public Labirinto carica() throws FormatoFileNonValidoException {
        try {
            String linea;
            while ((linea = reader.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;

                if (linea.equals("Stanze:")) {
                    caricaStanze();
                } else if (linea.equals("StanzeBuie:")) {
                    caricaStanzeBuie();
                } else if (linea.equals("StanzeBloccate:")) {
                    caricaStanzeBloccate();
                } else if (linea.equals("StanzeMagiche:")) {
                    caricaStanzeMagiche();
                } else if (linea.equals("Estremi:")) {
                    caricaEstremi();
                } else if (linea.equals("Attrezzi:")) {
                    caricaAttrezzi();
                } else if (linea.equals("Uscite:")) {
                    caricaUscite();
                } else if (linea.equals("Personaggi:")) {
                    caricaPersonaggi();
                } else {
                    throw new FormatoFileNonValidoException("Sezione sconosciuta: " + linea);
                }
            }
        } catch (IOException e) {
            throw new FormatoFileNonValidoException(e.getMessage());
        }
        return this.builder.getLabirinto();
    }

    private void caricaStanze() throws IOException {
        String linea;
        while ((linea = leggiLineaSezione()) != null) {
            this.builder.addStanza(new Stanza(linea.trim()));
        }
    }

    private void caricaStanzeBuie() throws IOException {
        String linea;
        while ((linea = leggiLineaSezione()) != null) {
            try (Scanner s = new Scanner(linea)) {
                if (s.hasNext()) {
                    String nome = s.next();
                    String luce = s.hasNext() ? s.next() : "";
                    this.builder.addStanzaBuia(nome, luce);
                }
            }
        }
    }

    private void caricaStanzeBloccate() throws IOException {
        String linea;
        while ((linea = leggiLineaSezione()) != null) {
            try (Scanner s = new Scanner(linea)) {
                if (s.hasNext()) {
                    String nome = s.next();
                    String dirStr = s.hasNext() ? s.next() : "";
                    String chiave = s.hasNext() ? s.next() : "";
                    this.builder.addStanzaBloccata(nome, dirStr, chiave);
                }
            }
        }
    }

    private void caricaStanzeMagiche() throws IOException {
        String linea;
        while ((linea = leggiLineaSezione()) != null) {
            try (Scanner s = new Scanner(linea)) {
                if (s.hasNext()) {
                    String nome = s.next();
                    int soglia = s.hasNextInt() ? s.nextInt() : 3;
                    this.builder.addStanzaMagica(nome, soglia);
                }
            }
        }
    }

    private void caricaEstremi() throws IOException, FormatoFileNonValidoException {
        String iniziale = leggiLineaSezione();
        if (iniziale == null) throw new FormatoFileNonValidoException("Manca la stanza iniziale");
        this.builder.addStanzaIniziale(iniziale.trim());

        String vincente = leggiLineaSezione();
        if (vincente == null) throw new FormatoFileNonValidoException("Manca la stanza vincente");
        this.builder.addStanzaVincente(vincente.trim());
    }

    private void caricaAttrezzi() throws IOException, FormatoFileNonValidoException {
        String linea;
        while ((linea = leggiLineaSezione()) != null) {
            try (Scanner s = new Scanner(linea)) {
                if (!s.hasNext()) continue;
                String nomeAttrezzo = s.next();
                if (!s.hasNextInt()) throw new FormatoFileNonValidoException("Peso mancante");
                int peso = s.nextInt();
                if (!s.hasNext()) throw new FormatoFileNonValidoException("Stanza mancante");
                String nomeStanza = s.next();
                this.builder.addAttrezzoAStanza(nomeStanza, nomeAttrezzo, peso);
            }
        }
    }

    private void caricaUscite() throws IOException, FormatoFileNonValidoException {
        String linea;
        while ((linea = leggiLineaSezione()) != null) {
            try (Scanner s = new Scanner(linea)) {
                if (!s.hasNext()) continue;
                String partenza = s.next();
                String direzioneStr = s.next();
                String destinazione = s.next();
                
                Direzione dir = Direzione.dallStringa(direzioneStr);
                if(dir == null) throw new FormatoFileNonValidoException("Direzione non valida: " + direzioneStr);
                
                this.builder.addAdiacenza(partenza, destinazione, dir);
            }
        }
    }

    private void caricaPersonaggi() throws IOException {
        String linea;
        while ((linea = leggiLineaSezione()) != null) {
            try (Scanner s = new Scanner(linea)) {
                if (!s.hasNext()) continue;
                String tipo = s.next();
                String nome = s.next();
                String pres = s.next().replace("\"", " ");
                String stanza = s.next();

                AbstractPersonaggio p = null;
                if (tipo.equalsIgnoreCase("Mago")) {
                    p = new Mago(nome, pres, null);
                } else if (tipo.equalsIgnoreCase("Strega")) {
                    p = new Strega(nome, pres);
                } else if (tipo.equalsIgnoreCase("Cane")) {
                    p = new Cane(nome, pres, null);
                }

                if (p != null) {
                    this.builder.addPersonaggioAStanza(stanza, p);
                }
            }
        }
    }

    private String leggiLineaSezione() throws IOException {
        reader.mark(1024);
        String linea = reader.readLine();
        if (linea == null) return null;
        String trim = linea.trim();
        if (trim.endsWith(":") && (trim.equals("Stanze:") || trim.equals("StanzeBuie:") || 
            trim.equals("StanzeBloccate:") || trim.equals("StanzeMagiche:") || 
            trim.equals("Estremi:") || trim.equals("Attrezzi:") || 
            trim.equals("Uscite:") || trim.equals("Personaggi:"))) {
            reader.reset();
            return null;
        }
        return linea;
    }

    public static class FormatoFileNonValidoException extends Exception {
        public FormatoFileNonValidoException(String msg) { super(msg); }
    }
}