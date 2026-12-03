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
     * Indique si le joueur possède la petite clé rouillée.
     * Valeur fixée à {@code true} pour simuler la possession de la clé,
     * en attendant une vraie gestion d'inventaire.
     */
    private static boolean possedeCleRouillee = true; 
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
     * est {@code 2}), redemandée tant qu'elle est fausse. La bonne réponse
     * révèle le chiffre {@code 5}.
     */
    @Override
    public void jouer() {
        
        System.out.println("Vous arrivez dans un couloir sombre doté d'une petite porte fermée par un vieux cadenas rouillé.");

        if (!possedeCleRouillee) {
            Affichage.echec("La porte est verrouillée. Il vous manque la petite clé rouillée ! Explorez d'abord la bibliothèque.");
            return;
        }

        System.out.println("Vous insérez la petite clé... Clic ! La porte s'ouvre. Vous entrez dans la pièce exiguë.");
        System.out.println("Sur un mur taché de suie, une phrase énigmatique est tracée au sang : ");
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