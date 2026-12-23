package src;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Reprsénte la Chambre rose, 4ème niveau du jeu.
 * Le joueur doit résoudre 3 énigmes pour pouvoir s'échapper de la chambre.
 * 
 * @author Margaux Riffard
 */
public class ChambreRose extends Piece implements Jouable {
    private final Chronometre chrono;
    private EtatChambre etat = EtatChambre.VERROUILLEE;
    private final Scanner scanner;
    
    /**
     * Construit la chambre rose et lui associe le chronomètre du jeu.
     * 
     * @param chrono
     * @param scanner
     */
    public ChambreRose(Chronometre chrono, Scanner scanner) {
        super("Chambre Rose", 4);
        this.chrono = chrono;
        this.scanner = scanner;
    }

    /**   
     * Afficher la description de la Chambre Rose lors de 
     * l'entrée du joueur dans le niveau
     * 
     * @see src.Piece#afficherDescription()
     */
    @Override 
    public void afficherDescription() {

        Affichage.titre("Niveau 4 : LA CHAMBRE ROSE");
        
        System.out.println("Vous entrez dans une chambre entièrement rose...");
        System.out.println();
        System.out.println("Des poupées en porcelaine vous observent.");
        System.out.println("Une boîte à musique joue toute seule.");

        Affichage.separation();

        System.out.println("Soudain, la porte se verrouille derrière vous.");
        System.out.println();
        System.out.println("Vous devez résoudre les 3 énigmes pour vous échapper.");
    
    }

/**
 * Lance le déroulement du niveau Chambre rose.
 * Présente les trois enigmes au joueur dans l'ordre
 * Vérifie le temps restant après chaque énigme
 * Dévérpouille la porte si toutes les énigmes sont résolues avant la fin du temps imparti.
 * 
 * @see src.Jouable#jouerNiveau()
 */
@Override 
public void jouerNiveau() {

    if (estTerminee()){
        System.out.println("La Chambre Rose est déjà terminée !");
        return;
    }

    afficherDescription();

    ArrayList<Enigme> enigmes = new ArrayList<>();
    enigmes.add(new EnigmePoupees(chrono, scanner));
    enigmes.add(new EnigmeMiroir(chrono, scanner));
    enigmes.add(new EnigmeBoiteMusique(chrono, scanner));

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
 * Déverouille la porte de la Chambre Rose
 * Si les 3 énigmes sont résolues
 * Modifie l'état de la chambre
 * Affiche un message de victoire si la porte est déverrouillée
 */
    private void ouvrirPorte(){
       if (etat == EtatChambre.VERROUILLEE){
        etat = EtatChambre.OUVERTE;

        Affichage.victoire("La porte de la chambre rose s'ouvre lentement...\n"
        +"Au bout d'un long couloir, vous apercevez enfin la lumière du jour !"
        +"Le coeur battant vous vous approchez de la sortie. Vous êtes libre ..."
        +"A peine vous sentez l'aire frais qu'un violent coup s'abat sur votre crâne. La lumière s'éloigne... puis tout devient noir.");
    }
}

/**
 * Vérifie si le niveau est terminé
 * 
 * @return true si la porte est ouverte, false sinon
 */
    public boolean estTerminee(){
        return etat == EtatChambre.OUVERTE;
    }
}

