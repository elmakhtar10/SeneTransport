package model.usager;

public class UsagerInexistantException extends RuntimeException {
    public UsagerInexistantException(String message) {
        super(message);
    }
}
