package pe.upn.spswagger.exception;

// Esto es una excepcion propia: se lanza cuando se busca una persona que no existe.
// El manejador global la convertira en una respuesta HTTP 404.
public class RecursoNoEncontradoException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}