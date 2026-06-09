package it.uniroma3.diadia;

import java.util.ArrayList;
import java.util.List;

public class IOSimulator implements IO {

    private List<String> righeDaLeggere;
    private int indiceRigaCorrente;
    private List<String> messaggiProdotti;

    public IOSimulator(List<String> righeDaLeggere) {
        this.righeDaLeggere = righeDaLeggere != null ? righeDaLeggere : new ArrayList<>();
        this.indiceRigaCorrente = 0;
        this.messaggiProdotti = new ArrayList<>();
    }

    @Override
    public void mostraMessaggio(String messaggio) {
        this.messaggiProdotti.add(messaggio);
    }

    @Override
    public String leggiRiga() {
        if (this.indiceRigaCorrente < this.righeDaLeggere.size()) {
            String riga = this.righeDaLeggere.get(this.indiceRigaCorrente);
            this.indiceRigaCorrente++;
            return riga;
        }
        return "fine"; // Termina in sicurezza se le righe simulate finiscono
    }

    public List<String> getMessaggiProdotti() {
        return this.messaggiProdotti;
    }

    // Verifica se un certo testo è stato stampato in qualche riga della simulazione
    public boolean contieneMessaggio(String sottoStringa) {
        for (String msg : this.messaggiProdotti) {
            if (msg != null && msg.contains(sottoStringa)) {
                return true;
            }
        }
        return false;
    }
}