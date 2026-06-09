package it.uniroma3.diadia.comandi;

/**
 * Interfaccia per la creazione di comandi.
 * Astrae il processo di parsing e istanziazione dei comandi.
 */
public interface FabbricaDiComandi {
    
    /**
     * Costruisce un comando a partire dalla stringa digitata dall'utente.
     * @param istruzione la riga completa inserita dall'utente
     * @return il comando corrispondente, pronto per essere eseguito
     */
    Comando costruisciComando(String istruzione);
}