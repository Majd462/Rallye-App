package fr.uga.iut2.genevent.modele.Enum;

import fr.uga.iut2.genevent.util.languages.Fr;

public enum EnumPoste {
    Pilote(Fr.PILOTE.getText()),
    Copilote(Fr.COPILOTE.getText()),
    Mecanicien(Fr.MECANICIEN.getText()),
    Commissaire_de_Course(Fr.COMMISSAIRE_DE_COURSE.getText()),
    Securite(Fr.SECURITE.getText()),
    Personnel_Soignant(Fr.PERSONNEL_SOIGNANT.getText());

    private final String text;

    EnumPoste(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }

    public static EnumPoste fromText(String text) {
        for (EnumPoste poste : EnumPoste.values()) {
            if (poste.getText().equals(text)) {
                return poste;
            }
        }
        throw new IllegalArgumentException("Aucun EnumPoste avec le texte " + text + " trouvé");
    }
}