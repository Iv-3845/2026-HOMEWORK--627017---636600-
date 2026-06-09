package it.uniroma3.diadia.comandi;

/**
 * Implementazione base della fabbrica di comandi.
 * Nota: come indicato dall'homework, l'instanziazione delle classi concrete
 * è temporanea. In futuro verrà rifattorizzata con pattern più flessibili.
 */
public class FabbricaDiComandiFisarmonica implements FabbricaDiComandi {

    @Override
    public Comando costruisciComando(String istruzione) {
        if (istruzione == null || istruzione.trim().isEmpty()) {
            Comando cmd = new ComandoNonValido();
            cmd.setParametro(null);
            return cmd;
        }

        // Split limitato a 2 parti: nome comando + eventuale parametro
        String[] parole = istruzione.trim().split("\\s+", 2);
        String nome = parole[0].toLowerCase();
        String parametro = (parole.length > 1) ? parole[1].trim() : null;

        Comando comando;
        switch (nome) {
            case "vai":    comando = new ComandoVai(); break;
            case "aiuto":  comando = new ComandoAiuto(); break;
            case "fine":   comando = new ComandoFine(); break;
            case "prendi": comando = new ComandoPrendi(); break;
            case "posa":   comando = new ComandoPosa(); break;
            case "guarda": comando = new ComandoGuarda(); break;
            default:       comando = new ComandoNonValido();
        }

        comando.setParametro(parametro);
        return comando;
    }
}