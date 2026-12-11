package ma.insea.roombook;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SalleTest {

    @Test
    void creerSalleAvecNumeroEtCapacite() {
        Salle salle = new Salle("A101", 30);
        
        assertEquals("A101", salle.getNumero());
        assertEquals(30, salle.getCapacite());
    }

    @Test
    void deuxSallesAvecMemeNumeroSontEgales() {
        Salle salle1 = new Salle("A101", 30);
        Salle salle2 = new Salle("A101", 50);
        
        assertEquals(salle1, salle2);
    }

    @Test
    void rejetteSalleAvecNumeroVide() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Salle("", 30);
        });
    }

    @Test
    void rejetteSalleAvecCapaciteNulle() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Salle("A101", 0);
        });
    }
}
