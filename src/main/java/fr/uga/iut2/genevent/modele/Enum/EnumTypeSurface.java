package fr.uga.iut2.genevent.modele.Enum;

import fr.uga.iut2.genevent.util.languages.Fr;

public enum EnumTypeSurface {
    Asphalte(Fr.ASPHALTE.getText()),
    Terre(Fr.TERRE.getText()),
    Sable(Fr.SABLE.getText()),
    Neige(Fr.NEIGE.getText()),
    Glace(Fr.GLACE.getText()),
    Gravier(Fr.GRAVIER.getText());

    private final String text;

    EnumTypeSurface(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }
}