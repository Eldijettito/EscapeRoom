package src;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Représente la pièce glacée, niveau 3 du jeu.
 * Le joueur doit résoudre 3 énigmes pour pouvoir sortir de la pièce.
 *
 * @author Raphael Guinet
 */
public class PieceGlacee extends Piece implements Jouable {

    private final Chronometre chrono;
    private final Scanner scanner;
    private EtatChambre etat = EtatChambre.VERROUILLEE;

    /** Liste des énigmes de la pièce. */
    private final ArrayList<Enigme> enigmes;

    /** Niveau de batterie de la lampe torche. */
    private int batterie;

    /** Indique si le joueur possède la barre métallique. */
    private boolean barreMetallique;

    /**
     * Construit la pièce glacée et initialise ses éléments.
     *
     * @param chrono le chronomètre global du jeu
     * @param scanner le scanner partagé par les énigmes
     */
    public PieceGlacee(Chronometre chrono, Scanner scanner) {
        super("Pièce Glacée", 3);

        this.chrono = chrono;
        this.scanner = scanner;
        this.enigmes = new ArrayList<>();
        this.batterie = 100;
        this.barreMetallique = false;

        enigmes.add(new EnigmeReactionExothermique(chrono, scanner, this));
        enigmes.add(new EnigmeCorpsCongele(chrono, scanner, this));
        enigmes.add(new EnigmePorteGelee(chrono, scanner, this));
    }

    /**
     * Affiche la description de la pièce glacée lors de l'entrée du joueur.
     *
     * @see src.Piece#afficherDescription()
     */
    @Override
    public void afficherDescription() {

        Affichage.titre("NIVEAU 3 : LA CHAMBRE FROIDE");

        System.out.println("Vous entrez dans une chambre froide.");
        System.out.println("Les murs sont recouverts de glace.");
        System.out.println("Une silhouette humaine est emprisonnée dans un bloc gelé.");
        System.out.println("La porte de sortie est bloquée.");

        Affichage.separation();

        System.out.println("Vous devez résoudre les 3 énigmes pour sortir.");
        System.out.println("Le chronomètre continue de tourner.");
    }

    /**
     * Lance le déroulement du niveau.
     * Présente les trois énigmes au joueur dans l'ordre.
     * Vérifie le temps restant après chaque énigme.
     * Déverrouille la porte si toutes les énigmes sont résolues.
     *
     * @see src.Jouable#jouerNiveau()
     */
    @Override
    public void jouerNiveau() {

        if (estTerminee()) {
            System.out.println("La pièce glacée est déjà terminée !");
            return;
        }

        afficherDescription();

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
     * Déverrouille la porte de la pièce glacée.
     * Modifie l'état de la pièce et affiche un message de victoire.
     */
    private void ouvrirPorte() {

        if (etat == EtatChambre.VERROUILLEE) {
            etat = EtatChambre.OUVERTE;

            Affichage.victoire(
                "La porte de la chambre froide s'ouvre lentement...\n"
                + "Vous pouvez maintenant passer à la pièce suivante.\n"
                + "Temps restant : " + chrono.tempsRestant() + " secondes.\n"
                + "Batterie restante : " + batterie + "%"
            );
        }
    }

    /**
     * Vérifie si le niveau est terminé.
     *
     * @return true si la porte est ouverte, false sinon
     */
    public boolean estTerminee() {
        return etat == EtatChambre.OUVERTE;
    }

    /**
     * Applique un malus de temps au chronomètre et l'affiche.
     *
     * @param secondes le nombre de secondes de malus
     */
    public void penaliser(int secondes) {
        chrono.ajouterMalus(secondes);
        System.out.println("Vous perdez " + secondes + " secondes.");
        System.out.println("Temps restant : " + chrono.tempsRestant() + " secondes.");
    }

    /**
     * Retourne la batterie de la lampe torche.
     *
     * @return la batterie en pourcentage
     */
    public int getBatterie() {
        return batterie;
    }

    /**
     * Consomme de la batterie sans descendre sous 0.
     *
     * @param pourcentage le pourcentage de batterie utilisé
     */
    public void consommerBatterie(int pourcentage) {
        batterie = Math.max(0, batterie - pourcentage);
    }

    /**
     * Indique si le joueur possède la barre métallique.
     *
     * @return true si le joueur possède la barre
     */
    public boolean possedeBarreMetallique() {
        return barreMetallique;
    }

    /**
     * Donne ou retire la barre métallique au joueur.
     *
     * @param possede true pour donner la barre, false pour la retirer
     */
    public void setBarreMetallique(boolean possede) {
        this.barreMetallique = possede;
    }
}