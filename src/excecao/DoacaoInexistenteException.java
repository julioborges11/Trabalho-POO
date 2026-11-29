package excecao;

public class DoacaoInexistenteException extends RuntimeException {
    public DoacaoInexistenteException(String message) {
        super(message);
    }
}
