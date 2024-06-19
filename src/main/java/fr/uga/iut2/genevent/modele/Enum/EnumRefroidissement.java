package fr.uga.iut2.genevent.modele.Enum;

import fr.uga.iut2.genevent.util.languages.Fr;

public enum EnumRefroidissement {
    Air(Fr.AIR.getText()),
    Liquide(Fr.LIQUIDE.getText());

    private final String text;

    EnumRefroidissement(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }

    public static EnumRefroidissement fromText(String text) {
        for (EnumRefroidissement refroidissement : EnumRefroidissement.values()) {
            if (refroidissement.getText().equals(text)) {
                return refroidissement;
            }
        }
        throw new IllegalArgumentException("Aucun EnumRefroidissement avec le texte " + text + " trouvé");
    }
}