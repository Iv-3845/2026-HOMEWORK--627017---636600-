package it.uniroma3.diadia;

import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.personaggi.Mago;
import it.uniroma3.diadia.personaggi.Cane;
import it.uniroma3.diadia.personaggi.Strega;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       
        try (Scanner scannerDiLinea = new Scanner(System.in)) {
            
            IO io = new IOConsole();
            
            Labirinto labirinto = Labirinto.newBuilder()
                    .addStanzaIniziale("Atrio")
                    .addStanza(new Stanza("Nido"))
                    .addStanza(new Stanza("Laboratorio"))
                    .addStanzaVincente("Biblioteca")
                    
                    .addAttrezzoAStanza("Atrio", "siringa", 1)
                    .addAttrezzoAStanza("Atrio", "scudo", 3)
                    .addAttrezzoAStanza("Nido", "chiave", 2)
                    .addAttrezzoAStanza("Laboratorio", "veleno", 4)
                    
                    .addPersonaggioAStanza("Atrio", new Mago("Merlino", "Sono un mago potente, se mi regali qualcosa potrei duplicarlo!", new Attrezzo("bacchetta", 2)))
                    .addPersonaggioAStanza("Laboratorio", new Cane("Fido", "Wof! Non mi passi se non mi dai del cibo!", new Attrezzo("osso", 1)))
                    .addPersonaggioAStanza("Nido", new Strega("Varana", "Hihihi! Se non mi saluti ti mando in una stanza a caso!"))
                    
                    .addAdiacenza("Atrio", "Biblioteca", it.uniroma3.diadia.ambienti.Direzione.NORD)
                    .addAdiacenza("Atrio", "Nido", it.uniroma3.diadia.ambienti.Direzione.EST)
                    .addAdiacenza("Atrio", "Laboratorio", it.uniroma3.diadia.ambienti.Direzione.OVEST)
                    
                    .addAdiacenza("Nido", "Atrio", it.uniroma3.diadia.ambienti.Direzione.OVEST)
                    .addAdiacenza("Laboratorio", "Atrio", it.uniroma3.diadia.ambienti.Direzione.EST)
                    
                    .getLabirinto();
            
            Diadia gioco = new Diadia(io, labirinto);
            gioco.gioca();
            
        } 
    }
}