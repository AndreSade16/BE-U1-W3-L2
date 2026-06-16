package andreasaderi.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(long id) {
        super("La riga con id " + id + " non è stata trovata.");
    }
}
