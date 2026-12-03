package src;
import java.util.Scanner;
/**
 * Deuxième énigme de la cave : la fouille de la zone de réveil.
 * Le joueur doit choisir entre fouiller le lit de camp (fausse piste) et
 * examiner le squelette, qui lui donne le deuxième chiffre du code du coffre.
 *
 * @author Bryann Levarlet
 */
public class EnigmeLit extends Enigme {
/**
     * Construit l'énigme de la fouille et lui associe le chronomètre du jeu.
     *
     * @param chrono le chronomètre partagé
     * @param scanner le scanner partagé
     */
    public EnigmeLit(Chronometre chrono, Scanner scanner) {
        super("Fouille de la Zone de Réveil", chrono, scanner);
    }
    /**
     * Lance l'énigme de la fouille.
     * <p>
     * Propose au joueur deux choix : fouiller le lit (leurre sans indice) ou
     * examiner le squelette (indice trouvé, chiffre {@code 3}). Le menu est
     * redemandé tant que le joueur n'a pas choisi le squelette, y compris
     * après une saisie invalide.
     */
    @Override
    public void jouer() {
        
        boolean aTrouveIndice = false;

        while (!aTrouveIndice) {
            System.out.println("Vous retournez fouiller la zone du réveil, près du lourd coffre métallique.");
            System.out.println("1 - Fouiller le vieux lit de camp crasseux");
            System.out.println("2 - Examiner le squelette au sol");
            System.out.print("Que faites-vous ? (1 ou 2) : ");
            String choix = scanner.nextLine().trim();

            if (choix.equals("1")) {
                System.out.println("\n[LEURRE] Vous plongez vos mains dans les vieux matelas déchirés... Il n'y a rien d'autre que de la poussière et une odeur de rance. C'était une fausse piste !\n");
            } else if (choix.equals("2")) {
                System.out.println("\nVous vous accroupissez près du squelette au sol...");
                System.out.println("En inspectant de plus près la bague en argent terni à son doigt osseux, vous remarquez un chiffre gravé : [ 3 ] !");
                Affichage.reussite("Chiffre débloqué : [ 3 ] (2ème chiffre du coffre).");
                aTrouveIndice = true;
            } else {
                System.out.println("Choix invalide. Entrez 1 ou 2.\n");
            }
        }
    }
}