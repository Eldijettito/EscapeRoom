
package src;

import java.util.Scanner;

public class TestJustePrix {
    public static void main(String[] args) {
        Chronometre chrono = new Chronometre(1800);
        chrono.demarrer();

        Scanner scanner = new Scanner(System.in);
        JustePrix jeu = new JustePrix(chrono, scanner);
        jeu.jouer();
    }
}
