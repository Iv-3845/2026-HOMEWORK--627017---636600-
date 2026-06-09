package it.uniroma3.diadia.comandi;

public class FabbricaComandiIntrospettiva {

    public Comando costruisciComando(String istruzione) {
        if (istruzione == null || istruzione.trim().isEmpty()) {
            return new ComandoNonValido();
        }

        String[] parole = istruzione.trim().split("\\s+", 2);
        String nomeComando = parole[0];
        String parametro = (parole.length > 1) ? parole[1] : null;

        String nomeClasseComando = Character.toUpperCase(nomeComando.charAt(0)) + nomeComando.substring(1).toLowerCase();
        String packageEClasse = "it.uniroma3.diadia.comandi.Comando" + nomeClasseComando;

        try {
            Class<?> classeComando = Class.forName(packageEClasse);
            Comando comando = (Comando) classeComando.getDeclaredConstructor().newInstance();
            comando.setParametro(parametro);
            return comando;
        } catch (Exception e) {
            Comando cmdNonValido = new ComandoNonValido();
            cmdNonValido.setParametro(nomeComando);
            return cmdNonValido;
        }
    }
}