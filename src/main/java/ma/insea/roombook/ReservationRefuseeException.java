package ma.insea.roombook;

/**
 * Exception levée lorsqu'une réservation ne peut pas être effectuée.
 */
public class ReservationRefuseeException extends Exception {
    public ReservationRefuseeException(String message) {
        super(message);
    }
}
