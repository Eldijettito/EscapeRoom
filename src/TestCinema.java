package src;

import java.util.Scanner;

public class TestCinema{

    public static void main(String[] args) {
        Chronometre chrono = new Chronometre(600);
        chrono.demarrer();

        // Creation du cinema
        Scanner scanner = new Scanner(System.in);
        Cinema cinema = new Cinema(chrono, scanner);

        // Lancement du niveau
        cinema.jouerNiveau();

    }
}
