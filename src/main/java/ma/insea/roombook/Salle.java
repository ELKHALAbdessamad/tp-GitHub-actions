package ma.insea.roombook;

import java.util.Objects;

/**
 * Représente une salle réservable.
 */
public class Salle {
    private final String numero;
    private final int capacite;

    public Salle(String numero, int capacite) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Le numéro de salle ne peut pas être vide");
        }
        if (capacite <= 0) {
            throw new IllegalArgumentException("La capacité doit être positive");
        }
        this.numero = numero;
        this.capacite = capacite;
    }

    public String getNumero() {
        return numero;
    }

    public int getCapacite() {
        return capacite;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Salle salle = (Salle) o;
        return Objects.equals(numero, salle.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }

    @Override
    public String toString() {
        return "Salle{" +
                "numero='" + numero + '\'' +
                ", capacite=" + capacite +
                '}';
    }
}
