package src;

import java.util.Scanner;

/**
 * Représente le sixième et dernier niveau de l'Escape Game : la forêt.
 * 
 * Le joueur doit résoudre une énigme finale composée de cinq chiffres
 * correspondant aux indices découverts dans les cinq lieux précédents.
 * 
 * Le joueur doit trouver le bon code avant que le chronomètre arrive à zéro.
 *
 * @author Ramy Djama
 * @version 2.0
 * @see Piece
 * @see Jouable
 * @see Chronometre
 * @see EnigmeCinqSouvenirs
 */
public class Foret extends Piece implements Jouable {

    /** Chronomètre utilisé pour gérer le temps restant du joueur. */
    private Chronometre chrono;

    /** Énigme finale du niveau. */
    private EnigmeCinqSouvenirs enigmeFinale;

    /**
     * Construit le niveau de la forêt et initialise son chronomètre
     * ainsi que son énigme.
     *
     * @param chrono chronomètre utilisé pendant le niveau
     * @param scanner le scanner partagé
     */
    public Foret(Chronometre chrono, Scanner scanner) {
        super("Foret", 6);
        this.chrono = chrono;
        this.enigmeFinale = new EnigmeCinqSouvenirs(chrono, scanner);
    }

    /**
     * Affiche la description narrative du dernier niveau.
     */
    @Override
    public void afficherDescription() {
        System.out.println("====================================");
        System.out.println("NIVEAU 6 : LE DERNIER SOUVENIR");
        System.out.println("====================================");
        System.out.println("Vous sortez de la cave et arrivez dans une forêt plongée dans le brouillard.");
        System.out.println("Au loin, vous apercevez un portail métallique. Derrière ce portail se trouve la sortie de l'Escape Game.");
        System.out.println("Sur le portail, une inscription apparaît :");
        System.out.println("« Cinq lieux. Cinq souvenirs. Une seule issue... »");
        System.out.println("====================================\n");
    }

    /**
     * Lance le déroulement du niveau final.
     *
     * Affiche la description, lance l'énigme des cinq souvenirs
     * puis détermine la fin du jeu en fonction de l'état du chronomètre.
     */
    @Override
    public void jouerNiveau() {

        afficherDescription();

        enigmeFinale.afficherNom();
        enigmeFinale.jouer();

        if (chrono.estTermine()) {
            finMortelle();
        } else {
            finVivante();
        }
    }

    /**
     * Affiche la fin positive du jeu lorsque le joueur réussit à s'échapper.
     */
    private void finVivante() {
        System.out.println("\nLe portail métallique s'ouvre lentement.");
        System.out.println("Le brouillard se dissipe et la lumière du jour vous aveugle.");
        System.out.println("Vous avez réussi à vous échapper vivant !");
        System.out.println("Temps restant : " + chrono.tempsRestant() + " secondes");
        System.out.println("\n=== FIN : VOUS ETES LIBRE ===");
    }

    /**
     * Affiche la fin du jeu lorsque le chronomètre arrive à zéro.
     */
    private void finMortelle() {
        System.out.println("\nLe chronomètre atteint zéro...");
        pause(1000);
        System.out.println("Le brouillard vous engloutit.");
        pause(1000);
        System.out.println("\nGAME OVER ! Le temps est écoulé.");
        System.out.println("\n=== FIN : VOUS N'AVEZ PAS SURVECU ===");
    }

    /**
     * Met temporairement le programme en pause.
     *
     * @param millisecondes durée de la pause en millisecondes
     */
    private void pause(int millisecondes) {
        try {
            Thread.sleep(millisecondes);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Vérifie si le joueur a réussi l'énigme finale
     * avant la fin du chronomètre.
     *
     * @return true si l'énigme est résolue et que le chronomètre
     *         n'est pas terminé, false sinon
     */
    public boolean estTerminee() {
        return enigmeFinale.estResolue() && !chrono.estTermine();
    }
}