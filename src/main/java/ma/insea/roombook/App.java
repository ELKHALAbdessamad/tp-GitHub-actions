package ma.insea.roombook;

public class App {
    public static void main(String[] args) {
        System.out.println("=== RoomBook API v1.0.0 ===");
        System.out.println("Système de réservation de salles");
        
        // Démonstration simple
        Salle salleA = new Salle("A101", 30);
        ServiceReservation service = new ServiceReservation();
        
        try {
            Reservation res1 = new Reservation("R001", salleA, "2024-12-15", 9, 11);
            service.ajouterReservation(res1);
            System.out.println("✓ Réservation acceptée : " + res1);
            
            Reservation res2 = new Reservation("R002", salleA, "2024-12-15", 14, 16);
            service.ajouterReservation(res2);
            System.out.println("✓ Réservation acceptée : " + res2);
            
        } catch (ReservationRefuseeException e) {
            System.err.println("✗ Réservation refusée : " + e.getMessage());
        }
        
        System.out.println("\nTotal des réservations : " + service.getReservations().size());
    }
}
