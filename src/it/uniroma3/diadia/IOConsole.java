package it.uniroma3.diadia;

import java.util.Scanner;

/**
 * Classe per gestire l'input/output da console.
 * Centralizza l'uso di System.out e System.in.
 */
public class IOConsole {

	public void mostraMessaggio(String msg) {
		System.out.println(msg);
	}

	public String leggiRiga() {
		Scanner scannerDiLinee = new Scanner(System.in);
		String riga = scannerDiLinee.nextLine();
		// scannerDiLinee.close(); // OMESSA
		return riga;
	}
}