package src;

import java.util.Scanner;

public class TestEnigmeBoiteMusique {
    public static void main(String[] args) {
        Chronometre chrono = new Chronometre(1800);
        chrono.demarrer();

        Scanner scanner = new Scanner(System.in);
        EnigmeBoiteMusique enigme = new EnigmeBoiteMusique(chrono, scanner);
        enigme.jouer();
    }
}
