
package src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

/**
 * 
 * 
 * ChambreRoseIT
 */
public class ChambreRoseIT {

    @Test
    void testChambreComplete() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();

        Scanner scanner = new Scanner("1\n3\n4271\n");
        ChambreRose chambre = new ChambreRose(chrono, scanner);

        chambre.jouerNiveau();

        assertTrue(chambre.estTerminee());
    }

    @Test
    void testChambreAvecErreurs() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();

        Scanner scanner = new Scanner("2\n1\n1\n3\n1234\n4271\n");
        ChambreRose chambre = new ChambreRose(chrono, scanner);

        chambre.jouerNiveau();

        assertTrue(chambre.estTerminee());
        assertTrue(chrono.tempsRestant() <= 65);
    }

    @Test
    void testGameOver() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();
        chrono.ajouterMalus(100);

        Scanner scanner = new Scanner("");
        ChambreRose chambre = new ChambreRose(chrono, scanner);

        chambre.jouerNiveau();

        assertFalse(chambre.estTerminee());
        assertTrue(chrono.estTermine());
    }

    @Test
    void testChambreDejaTerminee() {
        Chronometre chrono = new Chronometre(100);
        chrono.demarrer();

        Scanner scanner = new Scanner("1\n3\n4271\n");
        ChambreRose chambre = new ChambreRose(chrono, scanner);

       chambre.jouerNiveau();

        assertTrue(chambre.estTerminee());

        chambre.jouerNiveau();

        assertTrue(chambre.estTerminee());
    }
}
