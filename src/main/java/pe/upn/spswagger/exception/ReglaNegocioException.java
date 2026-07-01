package pe.upn.spswagger.exception;

// Esto es una excepcion propia: se lanza cuando se rompe una regla de negocio,
// por ejemplo intentar registrar un dni que ya existe.
// El manejador global la convertira en una respuesta HTTP 409 (conflicto).
public class ReglaNegocioException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}