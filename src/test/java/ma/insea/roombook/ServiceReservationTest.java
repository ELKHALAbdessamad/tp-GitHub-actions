package ma.insea.roombook;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

class ServiceReservationTest {

    private ServiceReservation service;
    private Salle salleA;
    private Salle salleB;

    @BeforeEach
    void setUp() {
        service = new ServiceReservation();
        salleA = new Salle("A101", 30);
        salleB = new Salle("B202", 50);
    }

    @Test
    void accepteReservationDansCreneauLibre() throws ReservationRefuseeException {
        Reservation res = new Reservation("R001", salleA, "2024-12-15", 9, 11);
        
        service.ajouterReservation(res);
        
        assertEquals(1, service.getReservations().size());
        assertTrue(service.getReservations().contains(res));
    }

    @Test
    void refuseDeuxReservationsQuiSeChevаuchent() throws ReservationRefuseeException {
        Reservation res1 = new Reservation("R001", salleA, "2024-12-15", 9, 11);
        Reservation res2 = new Reservation("R002", salleA, "2024-12-15", 10, 12);
        
        service.ajouterReservation(res1);
        
        assertThrows(ReservationRefuseeException.class, () -> {
            service.ajouterReservation(res2);
        });
    }

    @Test
    void accepteDeuxCreneauxQuiSeSuivent() throws ReservationRefuseeException {
        Reservation res1 = new Reservation("R001", salleA, "2024-12-15", 9, 11);
        Reservation res2 = new Reservation("R002", salleA, "2024-12-15", 11, 13);
        
        service.ajouterReservation(res1);
        service.ajouterReservation(res2);
        
        assertEquals(2, service.getReservations().size());
    }

    @Test
    void accepteReservationsDeSallesDifferentes() throws ReservationRefuseeException {
        Reservation res1 = new Reservation("R001", salleA, "2024-12-15", 9, 11);
        Reservation res2 = new Reservation("R002", salleB, "2024-12-15", 9, 11);
        
        service.ajouterReservation(res1);
        service.ajouterReservation(res2);
        
        assertEquals(2, service.getReservations().size());
    }

    @Test
    void accepteReservationsDeDatesDifferentes() throws ReservationRefuseeException {
        Reservation res1 = new Reservation("R001", salleA, "2024-12-15", 9, 11);
        Reservation res2 = new Reservation("R002", salleA, "2024-12-16", 9, 11);
        
        service.ajouterReservation(res1);
        service.ajouterReservation(res2);
        
        assertEquals(2, service.getReservations().size());
    }

    @Test
    void listeLesReservationsDUneSalle() throws ReservationRefuseeException {
        Reservation res1 = new Reservation("R001", salleA, "2024-12-15", 9, 11);
        Reservation res2 = new Reservation("R002", salleB, "2024-12-15", 9, 11);
        Reservation res3 = new Reservation("R003", salleA, "2024-12-15", 14, 16);
        
        service.ajouterReservation(res1);
        service.ajouterReservation(res2);
        service.ajouterReservation(res3);
        
        List<Reservation> reservationsSalleA = service.getReservationsParSalle(salleA);
        
        assertThat(reservationsSalleA)
            .hasSize(2)
            .containsExactlyInAnyOrder(res1, res3);
    }

    @Test
    void refuseReservationDontLaFinPrecedeLeDebut() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Reservation("R001", salleA, "2024-12-15", 11, 9);
        });
    }
}
