package fr.uga.iut2.genevent.modele.Exception;

public class AutreElementRelationPresentException extends Exception{

    private final Object objetPresent ;

    private final String rolesCorrespondantPresent;


    private final String rolesActuelPresent;

    public AutreElementRelationPresentException(Object objetPresent, String rolesCorrespondantPresent, String rolesActuelPresent) {
        this.objetPresent = objetPresent;
        this.rolesCorrespondantPresent = rolesCorrespondantPresent;
        this.rolesActuelPresent = rolesActuelPresent;
    }


    public Object getObjetPresent() {
        return objetPresent;
    }

    public String getRolesCorrespondantPresent() {
        return rolesCorrespondantPresent;
    }

    public String getRolesActuelsPresent() {
        return rolesActuelPresent;
    }
}
