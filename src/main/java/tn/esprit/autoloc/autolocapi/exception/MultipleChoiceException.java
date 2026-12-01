package tn.esprit.autoloc.autolocapi.exception;

public class MultipleChoiceException extends RuntimeException {


    public MultipleChoiceException(String resource, String field , String value) {
        super(resource +  " trouver plusieur fois avec " + field + " "+ value + " ");
    }
}