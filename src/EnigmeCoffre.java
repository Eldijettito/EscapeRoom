package src;
import java.util.Scanner;
/**
 * Énigme finale de la cave : le coffre de la salle principale.
 * Le joueur doit saisir le code à 4 chiffres reconstitué grâce aux indices
 * récupérés dans les énigmes précédentes. Il récupère alors la clé de la porte de sortie.
 *
 * @author Bryann Levarlet
 */
public class EnigmeCoffre extends Enigme {
 /**
     * Construit l'énigme du coffre et lui associe le chronomètre du jeu.
     *
     * @param chrono le chronomètre partagé
     * @param scanner utilisé pour lire les entrées de l'utilisateur
     */
    public EnigmeCoffre(Chronometre chrono, Scanner scanner) {
        super("Le Coffre de la Salle Principale", chrono, scanner);
    }
      /**
     * Lance l'énigme du coffre.
     * <p>
     * Demande au joueur de saisir le code à 4 chiffres tant qu'il n'est pas correct.
     * Chaque mauvaise saisie affiche un message d'échec, et l'énigme ne se termine
     * que lorsque le bon code est trouvé.
     */
    @Override
    public void jouer() {
        boolean codeTrouve = false;

        System.out.println("Vous êtes de retour devant le lourd coffre métallique du début.");
        System.out.println("Vous avez rassemblé tous les indices.");

        while (!codeTrouve) {
            System.out.print("Entrez le code à 4 chiffres du coffre : ");
            String codeSaisi = scanner.nextLine().trim();

            if (codeSaisi.equals("7352")) {
                Affichage.reussite("CLIC ! Le coffre s'ouvre ! Vous récupérez la grande clé de la porte de sortie !");
                codeTrouve = true;
            } else {
                Affichage.echec("Bip rouge ! Le code est incorrect. Le coffre reste verrouillé.");
                // Optionnel :on peut ajouter un malus de temps ici si vous le souhaitez
                // chrono.ajouterMalus(10); 
            }
        }
    }
}