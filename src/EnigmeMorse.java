package src;
import java.util.Scanner;
/**
 * Première énigme de la cave : la porte fermée et le terminal en Morse.
 * Le joueur doit déchiffrer le signal Morse affiché sur le terminal, à l'aide
 * du mémo de correspondance, pour obtenir le premier chiffre du code du coffre.
 *
 * @author Bryann Levarlet
 */
public class EnigmeMorse extends Enigme {
/**
     * Construit l'énigme du Morse et lui associe le chronomètre du jeu.
     *
     * @param chrono le chronomètre partagé
     * @param scanner le scanner partagé
     */
    public EnigmeMorse(Chronometre chrono, Scanner scanner) {
        super("La Porte et le Morse", chrono, scanner);
    }
    /**
     * Lance l'énigme du Morse.
     * <p>
     * Affiche le signal et le mémo de correspondance, puis demande une seule
     * réponse au joueur. Quelle que soit cette réponse, l'énigme se termine
     * et le chiffre {@code 7} est donné au joueur : une mauvaise réponse
     * affiche simplement un message d'échec.
     */
    @Override
    public void jouer() {
        
        System.out.println("Vous courez vers le fond de la cave pour fuir, mais...");
        System.out.println("La porte est fermée à double tour ! Un terminal lumineux clignote à côté d'elle.");
        System.out.println("Sur l'écran, un signal en Morse clignote lourdement : '( ( ( ( ----.  +  ..... )  ×  -....  +  ---..  ×  ...-- )  ÷  ....- )  +  ---.. )  ÷  .....'");
        System.out.println("Un mémo de correspondance est collé sur le terminal :(----- = 0, .---- = 1, ..--- = 2, ...-- = 3, ....- = 4, ..... = 5, -.... = 6, --... = 7, ---.. = 8, ----. = 9)");
        System.out.print("Entrez le chiffre correspondant au signal Morse : ");
        
           while (true) {
            String reponse = scanner.nextLine().trim();
            if (reponse.equals("7")) {
                Affichage.reussite("Bip vert ! Le terminal valide le code. Chiffre débloqué : [ 7 ]");
                break;
            } else {
                Affichage.echec("Erreur... Le terminal bourdonne, ce n'est pas le bon numéro. Essaie un autre chiffre.");
            }
        }
    }
}