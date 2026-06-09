package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.comandi.Comando;
import it.uniroma3.diadia.comandi.FabbricaComandiIntrospettiva;

public class Diadia {

    private static final String MESSAGGIO_BENVENUTO = 
            "Ti trovi nell'Atrio, un raggio di luce filtra dalla finestra.\n" +
            "Sotto il tavolo vedi una siringa. Un brivido ti scorre lungo la schiena...\n" +
            "Cerca di raggiungere la Biblioteca per salvarti!\n" +
            "I comandi disponibili sono: vai, prendi, posa, guarda, aiuto, saluta, interagisci, regala, fine.";

    private Partita partita;
    private IO io;

    public Diadia(IO io, Labirinto labirinto) {
        this.io = io;
        this.partita = new Partita(labirinto);
    }

    public void gioca() {
        this.io.mostraMessaggio(MESSAGGIO_BENVENUTO);
        String istruzione;
        do {
            istruzione = this.io.leggiRiga();
        } while (!processaIstruzione(istruzione));
    }

    private boolean processaIstruzione(String istruzione) {
        FabbricaComandiIntrospettiva fabbrica = new FabbricaComandiIntrospettiva();
        Comando comandoDaEseguire = fabbrica.costruisciComando(istruzione);
        comandoDaEseguire.esegui(this.partita, this.io);
        
        if (this.partita.vinta()) {
            this.io.mostraMessaggio("Hai vinto!");
            return true;
        }
        if (this.partita.isFinita()) {
            this.io.mostraMessaggio("Partita terminata.");
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        IO io = new IOConsole();
        
        Labirinto labirinto = Labirinto.newBuilder()
                .addStanzaIniziale("Atrio")
                .addAttrezzoAStanza("Atrio", "siringa", 1)
                .addStanzaVincente("Biblioteca")
                .addAdiacenza("Atrio", "Biblioteca", it.uniroma3.diadia.ambienti.Direzione.NORD)
                .getLabirinto();
        
        Diadia gioco = new Diadia(io, labirinto);
        gioco.gioca();
    }
}