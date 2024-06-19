package fr.uga.iut2.genevent.modele.Enum;

import fr.uga.iut2.genevent.util.languages.Fr;

public enum EnumMotricite {
    FWD(Fr.FWD.getText()),
    RWD(Fr.RWD.getText()),
    AWD(Fr.AWD.getText());

    private final String text;

    EnumMotricite(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }

    public static EnumMotricite fromText(String text) {
        for (EnumMotricite motricite : EnumMotricite.values()) {
            if (motricite.getText().equals(text)) {
                return motricite;
            }
        }
        throw new IllegalArgumentException("Aucun EnumMotricite avec le texte " + text + " trouvé");
    }
}