package src;

import java.util.Scanner;

public class TestEnigmeMiroir {
    public static void main(String[] args) {
        Chronometre chrono = new Chronometre(1800);
        chrono.demarrer();

        Scanner scanner = new Scanner(System.in);
        EnigmeMiroir enigme = new EnigmeMiroir(chrono, scanner);
        enigme.jouer();
    }
}
