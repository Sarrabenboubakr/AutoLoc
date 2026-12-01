package tn.esprit.autoloc.autolocapi.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resource, String id) {
        super(resource + " avec l'id " + id + " est introuvable");
    }
    public ResourceNotFoundException(String resource, String field ,String value) {
        super(resource +  " introuvable avec " + field + " "+ value + " ");
    }
}