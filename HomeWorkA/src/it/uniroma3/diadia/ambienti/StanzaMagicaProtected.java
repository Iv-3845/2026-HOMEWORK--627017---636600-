package it.uniroma3.diadia.ambienti;

public class StanzaMagicaProtected extends StanzaProtected {
    private String attrezzoMagico;

    public StanzaMagicaProtected(String nome, String attrezzoMagico) {
        super(nome);
        this.attrezzoMagico = attrezzoMagico;
    }

    @Override
    public String getDescrizione() {
        boolean trovato = false;
        // Accesso DIRETTO ai campi protetti (senza usare hasAttrezzo())
        for (int i = 0; i < this.numeroAttrezzi; i++) {
            if (this.attrezzi[i] != null && this.attrezzi[i].getNome().equals(attrezzoMagico)) {
                trovato = true;
                break;
            }
        }

        if (trovato) {
            return super.getDescrizione();
        } else {
            return "Qui c'è una magia che non capisci...";
        }
    }
}