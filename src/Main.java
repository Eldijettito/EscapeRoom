package src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Chronometre chrono = new Chronometre(1800);
        chrono.demarrer();

        Cinema cinema = new Cinema(chrono, scanner);
        ChambreRose chambre = new ChambreRose(chrono, scanner);

        System.out.println("Niveau" + cinema.getNumero());
        System.out.println("Nom de la pièce: " + cinema.getNom());

        cinema.jouerNiveau();

if (!cinema.estTerminee() || chrono.estTermine()) {
    System.out.println("Fin de la partie !");
    return;
}
PieceHopital hopital = new PieceHopital(chrono, scanner);
hopital.jouerNiveau();

if (!hopital.estTerminee() || chrono.estTermine()) {
    System.out.println("Fin de la partie !");
    return;
}

PieceGlacee chambreFroide = new PieceGlacee(chrono, scanner);
chambreFroide.jouerNiveau();

if (!chambreFroide.estTerminee() || chrono.estTermine()) {
    System.out.println("Fin de la partie !");
    return;
}

chambre.jouerNiveau();

if (!chambre.estTerminee() || chrono.estTermine()) {
    System.out.println("Fin de la partie !");
    return;
}

    Cave cave = new Cave(chrono, scanner);
    cave.jouerNiveau();

if (!cave.estTerminee() || chrono.estTermine()) {
    System.out.println("Fin de la partie !");
    return;
}
    Foret foret = new Foret(chrono, scanner);
    foret.jouerNiveau();

if (!foret.estTerminee() || chrono.estTermine()) {
    System.out.println("Fin de la partie !");
    return;
}
JustePrix justePrix = new JustePrix(chrono, scanner);
justePrix.jouer();
}
}