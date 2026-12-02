package src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class TestEnigmeCorpsCongele {

    @Test
    public void testRecuperationBarreMetallique() {
        Chronometre chrono = new Chronometre(300);
        PieceGlacee piece = new PieceGlacee(chrono, new Scanner(""));

        // Réponses simulées : zone correcte, lampe, clé, système
        Scanner scanner = new Scanner("1\n\n\n\n");
        EnigmeCorpsCongele enigme =
            new EnigmeCorpsCongele(chrono, scanner, piece);

        enigme.jouer();

        assertTrue(piece.possedeBarreMetallique());
    }

    @Test
    public void testConsommationBatterie() {
        Chronometre chrono = new Chronometre(300);
        PieceGlacee piece = new PieceGlacee(chrono, new Scanner(""));

        Scanner scanner = new Scanner("1\n\n\n\n");
        EnigmeCorpsCongele enigme =
            new EnigmeCorpsCongele(chrono, scanner, piece);

        enigme.jouer();

        assertEquals(90, piece.getBatterie());
    }
}