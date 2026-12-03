package src;

import java.util.Scanner;

public class TestChambreRose {
    public static void main(String[] args) {
        Chronometre chrono = new Chronometre(1800);
        chrono.demarrer();

        Scanner scanner = new Scanner(System.in);
        ChambreRose chambre = new ChambreRose(chrono, scanner);

        chambre.jouerNiveau();

        System.out.println("\nLe niveau est terminé : " + chambre.estTerminee());
    }
}
