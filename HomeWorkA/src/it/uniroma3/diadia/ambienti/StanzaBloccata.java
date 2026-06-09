package it.uniroma3.diadia.ambienti;

public class StanzaBloccata extends Stanza {

    private Direzione direzioneBloccata;
    private String attrezzoSbloccante;

    public StanzaBloccata(String nome, String direzioneBloccata, String attrezzoSbloccante) {
        super(nome);
        this.direzioneBloccata = Direzione.dallStringa(direzioneBloccata);
        this.attrezzoSbloccante = attrezzoSbloccante;
    }

    @Override
    public Stanza getStanzaAdiacente(Direzione direzione) {
        if (this.direzioneBloccata == direzione && !this.hasAttrezzo(this.attrezzoSbloccante)) {
            return this;
        }
        return super.getStanzaAdiacente(direzione);
    }

    @Override
    public String getDescrizione() {
        if (!this.hasAttrezzo(this.attrezzoSbloccante)) {
            return super.getDescrizione() + "\nAttenzione! L'uscita a " + this.direzioneBloccata + " è bloccata. Ti serve: " + this.attrezzoSbloccante;
        }
        return super.getDescrizione();
    }
}