package src;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Représente la Cave, niveau du jeu.
 * Le joueur doit traverser les étapes et résoudre les énigmes pour s'échapper.
 *
 * @author Bryann Levarlet
 */
public class Cave extends Piece implements Jouable {
    /** Scanner utilisé pour lire les entrées de l'utilisateur. */
    private Scanner scanner;
   /**Chronomètre partagé par toutes les énigmes de la cave. */
    private final Chronometre chrono;
    /** État de la porte principale : verrouillée tant que toutes les énigmes ne sont pas résolues. */
    private EtatChambre etat = EtatChambre.VERROUILLEE;

    /**
     * Construit la cave et lui associe le chronomètre du jeu.
     * 
     * @param chrono le chronomètre partagé
     * @param scanner le scanner partagé
     */
    public Cave(Chronometre chrono, Scanner scanner) {
        super("Cave", 5);
        this.chrono = chrono;
        this.scanner = scanner;
    }
     /**
     * Affiche le titre du niveau et le texte d'introduction
     * qui plonge le joueur dans l'ambiance de la cave.
     */
    @Override
    public void afficherDescription() {
        Affichage.titre("Niveau 5 : LA CAVE");
        
        System.out.println("Vous reprenez conscience dans une obscurité totale, le crâne en feu.");
        System.out.println("Vous avez le goût du sang dans la bouche : quelqu'un vous a assommé.");
        System.out.println("Encore allongé sur le sol glacé et poisseux, vous vous relevez en sursaut...");
        
        Affichage.separation();
    }
    /**
     * Lance le niveau de la cave.
     * <p>
     * Les énigmes s'enchaînent dans un ordre fixe : Morse, lit, bibliothèque,
     * petite salle puis coffre. Le niveau s'arrête sur un game over dès que
     * le chronomètre est écoulé. Si toutes les énigmes sont résolues
     * à temps, la porte principale s'ouvre.
     * <p>
     * Si la cave est déjà terminée, un message est affiché et rien d'autre
     * n'est exécuté.
     */
    @Override
    public void jouerNiveau() {
        if (estTerminee()) {
            System.out.println("La Cave est déjà terminée !");
            return;
        }

        afficherDescription();

        // On liste les énigmes/étapes de façon linéaire, héritant toutes de Enigme
        ArrayList<Enigme> enigmes = new ArrayList<>();
        enigmes.add(new EnigmeMorse(chrono, scanner));
        enigmes.add(new EnigmeLit(chrono, scanner));
        enigmes.add(new EnigmeBibliotheque(chrono, scanner));
        enigmes.add(new EnigmePetiteSalle(chrono, scanner));
        enigmes.add(new EnigmeCoffre(chrono, scanner));

        for (Enigme enigme : enigmes) {
            if (chrono.estTermine()) {
                Affichage.gameOver();
                return;
            }

            enigme.afficherNom();
            enigme.jouer();

            if (chrono.estTermine()) {
                Affichage.gameOver();
                return;
            }
        }

        ouvrirPorte();
    }
    /**
     * Ouvre la porte principale de la cave et affiche le message de victoire.
     * N'a d'effet que si la porte est encore verrouillée.
     */
    private void ouvrirPorte() {
        if (etat == EtatChambre.VERROUILLEE) {
            etat = EtatChambre.OUVERTE;
            Affichage.victoire("La porte principale de la cave s'ouvre dans un grincement strident !\n" +
                               "Vous vous enfuyez de la cave en courant !");
        }
    }
    /**
     * Indique si la cave a été terminée.
     * 
     * @return {@code true} si la porte principale est ouverte, {@code false} sinon
     */
    public boolean estTerminee() {
        return etat == EtatChambre.OUVERTE;
    }
}