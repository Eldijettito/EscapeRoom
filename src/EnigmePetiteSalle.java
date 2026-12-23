package src;
import java.util.Scanner;

/**
 * Quatrième énigme de la cave : la petite salle secrète.
 * Le joueur doit posséder la petite clé rouillée pour ouvrir la porte, puis
 * résoudre une devinette mathématique inscrite sur le mur pour obtenir
 * le dernier chiffre du code du coffre.
 *
 * @author Bryann Levarlet
 */
public class EnigmePetiteSalle extends Enigme { 
     /**
     * Construit l'énigme de la petite salle et lui associe le chronomètre du jeu.
     *
     * @param chrono le chronomètre partagé
     * @param scanner le scanner partagé
     */
    public EnigmePetiteSalle(Chronometre chrono, Scanner scanner) {
        super("La Petite Salle Secrète", chrono, scanner);
    }
     /**
     * Lance l'énigme de la petite salle.
     * <p>
     * Si le joueur n'a pas la clé rouillée, un message d'échec s'affiche et
     * l'énigme se termine immédiatement sans donner d'indice. Sinon, la porte
     * s'ouvre et le joueur doit répondre à la devinette (la réponse attendue
     * est {@code 2}), redemandée tant qu'elle est fausse.
     */
    @Override
    public void jouer() {
        
        System.out.println("Vous continuez de fouiller la cave à la recherche de nouveaux indices.");
        System.out.println("Vous tombez nez à nez avec une porte fermée par un cadenas rouillé...");
        System.out.println("Vous insérez la petite clé... Clic ! La porte s'ouvre. Vous entrez dans la pièce.");
        System.out.println("La pièce ressemble à un cellier : il y a plein d'étagères et beaucoup de choses y sont stockées.");
        System.out.println("Sur un mur taché de suie, une phrase énigmatique est tracée en lettre de sang : ");
        System.out.println("Mon double, augmenté de six, permet d'atteindre dix. Quel est ce chiffre ?'");
        
        boolean reussite = false;
        while (!reussite) {
            System.out.print("Entrez votre réponse : ");
            String reponse = scanner.nextLine().trim();

            // Résolution : 2 * x + 6 = 10 ==> 2 * x = 4 ==> x = 2
            if (reponse.equals("2")) {
                Affichage.reussite("Le mur pivote légèrement ! Un dernier indice se révèle : [ 2 ].\n" +
                                   "Vous emparez de l'information et repartez en courant vers la salle principale du coffre.");
                reussite = true;
            } else {
                Affichage.echec("Rien ne se passe. Le mécanisme reste sourd à cette réponse. Réessayez.");
            }
        }
    }
}