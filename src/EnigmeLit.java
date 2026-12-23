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
            System.out.println("Devant vous un vieux lit de camp crasseux et à droite un squelette au sol");
            System.out.println("1 - Fouiller le vieux lit de camp crasseux");
            System.out.println("2 - Examiner le squelette au sol");
            System.out.print("Que faites-vous ? (1 ou 2) : ");
            String choix = scanner.nextLine().trim();

            if (choix.equals("1")) {
                System.out.println("\n1 - Regarder sous le lit");
                System.out.println("2 - Regarder derrière l'oreiller");
                System.out.println("3 - Soulever le matelas");
                System.out.print("Que faites-vous ? (1, 2 ou 3) : ");
                String choixLit = scanner.nextLine().trim();

                if (choixLit.equals("1")) {
                    System.out.println("\nDeux petits yeux rouges vous fixent... puis le rat détale. Rien d'autre.\n");
                } else if (choixLit.equals("2")) {
                    System.out.println("\nUne vieille photo déchirée d'un homme qui sourit à coté du coffre. Au dos : « Il ne l'a jamais quittée. »\n");
                } else if (choixLit.equals("3")) {
                    System.out.println("\nDe la poussière, une odeur de rance et un ressort rouillé qui vous pique le doigt. Fausse piste !\n");
                } else {
                    System.out.println("Choix invalide.\n");
                }
            } else if (choix.equals("2")) {
                System.out.println("\n1 - Regarder dans le crâne");
                System.out.println("2 - Regarder derrière lui");
                System.out.println("3 - Regarder sa main");
                System.out.print("Que faites-vous ? (1, 2 ou 3) : ");
                String choixSquelette = scanner.nextLine().trim();

                if (choixSquelette.equals("1")) {
                    System.out.println("\nUne araignée sort d'une orbite vide. Vous reculez d'un bond !\n");
                } else if (choixSquelette.equals("2")) {
                    System.out.println("\nDes traits gravés sur le mur comptent les jours. La dernière s'arrête net...\n");
                } else if (choixSquelette.equals("3")) {
                    System.out.println("\nSes doigts osseux serrent une bague en argent terni. Un chiffre y est gravé : [ 3 ] !");
                    Affichage.reussite("Chiffre débloqué : [ 3 ].");
                    aTrouveIndice = true;
                } else {
                    System.out.println("Choix invalide.\n");
                }
            } else {
                System.out.println("Choix invalide. Entrez 1 ou 2.\n");
            }
        }
        }
    }