package ma.insea.roombook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service de gestion des réservations de salles.
 */
public class ServiceReservation {
    private final List<Reservation> reservations;

    public ServiceReservation() {
        this.reservations = new ArrayList<>();
    }

    /**
     * Ajoute une nouvelle réservation si elle ne chevauche aucune réservation existante.
     * 
     * @param reservation la réservation à ajouter
     * @throws ReservationRefuseeException si la réservation chevauche une réservation existante
     */
    public void ajouterReservation(Reservation reservation) throws ReservationRefuseeException {
        if (reservation == null) {
            throw new IllegalArgumentException("La réservation ne peut pas être nulle");
        }

        // Vérifier s'il existe un chevauchement avec une réservation existante
        for (Reservation existante : reservations) {
            if (existante.chevauche(reservation)) {
                throw new ReservationRefuseeException(
                    "La réservation chevauche une réservation existante : " + existante.getId()
                );
            }
        }

        reservations.add(reservation);
    }

    /**
     * Retourne la liste des réservations.
     */
    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    /**
     * Retourne la liste des réservations pour une salle donnée.
     */
    public List<Reservation> getReservationsParSalle(Salle salle) {
        if (salle == null) {
            throw new IllegalArgumentException("La salle ne peut pas être nulle");
        }
        
        return reservations.stream()
                .filter(r -> r.getSalle().equals(salle))
                .collect(Collectors.toList());
    }
}
