package it.uniroma3.diadia.ambienti;

public class StanzaBuia extends Stanza {

    private String attrezzoChiaveLuce;

    public StanzaBuia(String nome, String attrezzoChiaveLuce) {
        super(nome);
        this.attrezzoChiaveLuce = attrezzoChiaveLuce;
    }

    @Override
    public String getDescrizione() {
        if (this.hasAttrezzo(this.attrezzoChiaveLuce)) {
            return super.getDescrizione();
        }
        return "Qui c'è un buio pesto... ti serve qualcosa per far luce!";
    }
}