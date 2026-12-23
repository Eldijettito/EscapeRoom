package src;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Représente la chambre d'hôpital, 2ème niveau du jeu.
 * Le joueur doit résoudre 3 énigmes pour pouvoir s'échapper
 * de la chambre.
 *
 * @author Coline
 */
public class PieceHopital extends Piece implements Jouable {

    private final Chronometre chrono;
    private EtatHopital etat = EtatHopital.VERROUILLEE;
    private final Scanner scanner;

    /**
     * Construit la pièce Hôpital et lui associe
     * le chronomètre global du jeu.
     *
     * @param chrono chronomètre du jeu
     */
    public PieceHopital(Chronometre chrono, Scanner scanner) {
        super("Hôpital", 2);
        this.chrono = chrono;
        this.scanner = scanner;
    }

    /**
     * Affiche la description de l'hôpital lors de
     * l'entrée du joueur dans le niveau.
     *
     * @see src.Piece#afficherDescription()
     */
    @Override
    public void afficherDescription() {

        Affichage.titre("Niveau 2 : L'HÔPITAL");

        System.out.println("Vous entrez dans une chambre d'hôpital abandonnée...");
        System.out.println();
        System.out.println("Un lit médicalisé se trouve au centre de la pièce.");
        System.out.println("Un dossier médical est posé sur une table.");
        System.out.println("Un ordinateur est encore allumé.");
        System.out.println();

        Affichage.separation();

        System.out.println("Soudain, la porte se verrouille derrière vous.");
        System.out.println();
        System.out.println("Un clavier numérique bloque la sortie.");
        System.out.println("Vous devez résoudre les 3 énigmes pour trouver le code.");

    }

    /**
     * Lance le déroulement du niveau Hôpital.
     * Présente les trois énigmes au joueur dans l'ordre :
     * le dossier médical, les analyses sanguines et le code final.
     * Vérifie le temps restant après chaque énigme.
     * Déverrouille la porte si toutes les énigmes sont résolues
     * avant la fin du temps imparti.
     *
     * @see src.Jouable#jouerNiveau()
     */
    @Override
    public void jouerNiveau() {

        if (estTerminee()) {
            System.out.println("L'Hôpital est déjà terminé !");
            return;
        }

        afficherDescription();

        ArrayList<Enigme> enigmes = new ArrayList<>();

        enigmes.add(new EnigmeDossierMedical(chrono, scanner));
        enigmes.add(new EnigmeAnalyseSanguine(chrono, scanner));
        enigmes.add(new EnigmeCodeHopital(chrono, scanner));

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
     * Déverrouille la porte de l'Hôpital.
     * Modifie l'état de la pièce et affiche un message
     * de victoire lorsque les trois énigmes sont terminées.
     */
    private void ouvrirPorte() {

        if (etat == EtatHopital.VERROUILLEE) {

            etat = EtatHopital.OUVERTE;

            Affichage.victoire(
                "Le clavier émet un bip sonore...\n"
                + "La porte de l'hôpital s'ouvre lentement.\n"
                + "Vous pouvez maintenant passer à la pièce suivante."
            );
        }
    }
    /**
     * Vérifie si le niveau est terminé.
     *
     * @return true si la porte est ouverte, false sinon
     */
    public boolean estTerminee() {

        return etat == EtatHopital.OUVERTE;
    }
}
