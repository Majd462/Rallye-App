package fr.uga.iut2.genevent.modele.Enum;

import fr.uga.iut2.genevent.util.languages.Fr;

import java.io.IOException;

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

    public static EnumTypeSurface parseTypeSurface(String typeSurfaceStr) throws IOException {
        for (EnumTypeSurface type : EnumTypeSurface.values()) {
            if (type.getText().equals(typeSurfaceStr)) {
                return type;
            }
        }
        throw new IOException("Le type de surface est invalide.");
    }
}
