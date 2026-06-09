package it.uniroma3.diadia.ambienti;

public enum Direzione {
    NORD, SUD, EST, OVEST;

    public static Direzione dallStringa(String direzione) {
        if (direzione == null) return null;
        try {
            return Direzione.valueOf(direzione.toUpperCase().trim());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}