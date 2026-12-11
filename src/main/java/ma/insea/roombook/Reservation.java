package ma.insea.roombook;

import java.util.Objects;

/**
 * Représente une réservation de salle pour un créneau horaire donné.
 */
public class Reservation {
    private final String id;
    private final Salle salle;
    private final String date;
    private final int heureDebut;
    private final int heureFin;

    public Reservation(String id, Salle salle, String date, int heureDebut, int heureFin) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("L'ID ne peut pas être vide");
        }
        if (salle == null) {
            throw new IllegalArgumentException("La salle ne peut pas être nulle");
        }
        if (date == null || date.isBlank()) {
            throw new IllegalArgumentException("La date ne peut pas être vide");
        }
        if (heureDebut < 0 || heureDebut > 23) {
            throw new IllegalArgumentException("L'heure de début doit être entre 0 et 23");
        }
        if (heureFin < 0 || heureFin > 24) {
            throw new IllegalArgumentException("L'heure de fin doit être entre 0 et 24");
        }
        if (heureFin <= heureDebut) {
            throw new IllegalArgumentException("L'heure de fin doit être après l'heure de début");
        }
        
        this.id = id;
        this.salle = salle;
        this.date = date;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
    }

    public String getId() {
        return id;
    }

    public Salle getSalle() {
        return salle;
    }

    public String getDate() {
        return date;
    }

    public int getHeureDebut() {
        return heureDebut;
    }

    public int getHeureFin() {
        return heureFin;
    }

    /**
     * Vérifie si cette réservation chevauche une autre réservation.
     * Deux réservations se chevauchent si elles concernent la même salle,
     * la même date, et que leurs créneaux horaires se superposent.
     */
    public boolean chevauche(Reservation autre) {
        if (!this.salle.equals(autre.salle) || !this.date.equals(autre.date)) {
            return false;
        }
        
        // Deux créneaux se chevauchent si l'un commence avant que l'autre ne finisse
        // ET si l'autre commence avant que le premier ne finisse
        return this.heureDebut < autre.heureFin && autre.heureDebut < this.heureFin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reservation that = (Reservation) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id='" + id + '\'' +
                ", salle=" + salle.getNumero() +
                ", date='" + date + '\'' +
                ", créneau=" + heureDebut + "h-" + heureFin + "h" +
                '}';
    }
}
