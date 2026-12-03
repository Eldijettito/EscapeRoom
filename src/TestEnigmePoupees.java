package src;

import java.util.Scanner;

public class TestEnigmePoupees {
    public static void main(String[] args) {
        Chronometre chrono = new Chronometre(1800);
        chrono.demarrer();

        Scanner scanner = new Scanner(System.in);
        EnigmePoupees enigme = new EnigmePoupees(chrono, scanner);
        enigme.jouer();
    }
}
