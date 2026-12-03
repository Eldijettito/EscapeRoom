
package src;

import java.util.Scanner;

public class TestCave {
    public static void main(String[] args) {

        Chronometre chrono = new Chronometre(1800);
        chrono.demarrer();
        
        Scanner scanner = new Scanner(System.in);
        Cave chambre = new Cave(chrono, scanner);

        chambre.afficherDescription();

    }
}
