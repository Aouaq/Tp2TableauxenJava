package ex10;

public class CarreMagique {

    /**
     * Vérifie si la matrice 3x3 m est un carré magique.
     * Un carré magique 3x3 est une matrice où :
     * - toutes les lignes,
     * - toutes les colonnes,
     * - et les deux diagonales
     * ont exactement la même somme.
     *
     * @param m matrice 3x3 d'entiers
     * @return true si c'est un carré magique, false sinon
     */
    public static boolean estCarreMagique(int[][] m) {
        // Vérification de base : matrice non null et 3x3
        if (m == null || m.length != 3) {
            return false;
        }
        for (int i = 0; i < 3; i++) {
            if (m[i] == null || m[i].length != 3) {
                return false;
            }
        }

        // Calcul de la somme de référence : première ligne
        int ref = m[0][0] + m[0][1] + m[0][2];

        // Vérification des lignes
        for (int i = 1; i < 3; i++) {
            if (m[i][0] + m[i][1] + m[i][2] != ref) {
                return false;
            }
        }

        // Vérification des colonnes
        for (int j = 0; j < 3; j++) {
            if (m[0][j] + m[1][j] + m[2][j] != ref) {
                return false;
            }
        }

        // Vérification des diagonales
        // Diagonale principale : m[0][0], m[1][1], m[2][2]
        if (m[0][0] + m[1][1] + m[2][2] != ref) {
            return false;
        }
        // Diagonale secondaire : m[0][2], m[1][1], m[2][0]
        if (m[0][2] + m[1][1] + m[2][0] != ref) {
            return false;
        }

        // Toutes les sommes sont égales
        return true;
    }

    // ======================== TESTS ========================

    public static void main(String[] args) {
        // Test 1 : Carré magique classique
        int[][] magique = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}
        };

        // Test 2 : Non magique (dernière valeur changée)
        int[][] nonMagique = {
                {2, 7, 6},
                {9, 5, 1},
                {4, 3, 7}  // 8 → 7 : casse la magie
        };

        // Test 3 : Tout identique (techniquement magique)
        int[][] toutIdentique = {
                {1, 1, 1},
                {1, 1, 1},
                {1, 1, 1}
        };

        // Test 4 : Avec valeurs négatives (magique)
        int[][] negatifMagique = {
                { 2, -1,  4},
                {-3,  5,  0},
                { 6,  1, -2}
        };
        // Vérif rapide : ligne 1: 2-1+4=5, col 1: 2-3+6=5, diag: 2+5-2=5, etc. → oui magique

        // Test 5 : Matrice aléatoire non magique
        int[][] aleatoire = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        // Tableau des tests
        int[][][] tests = {magique, nonMagique, toutIdentique, negatifMagique, aleatoire};
        String[] descriptions = {
                "Carré magique classique (8 1 6 / 3 5 7 / 4 9 2)",
                "Non magique (valeur modifiée)",
                "Tout identique (1 partout)",
                "Avec valeurs négatives (magique)",
                "Matrice séquentielle 1 à 9 (non magique)"
        };

        System.out.println("=== Tests du carré magique 3x3 ===\n");

        for (int i = 0; i < tests.length; i++) {
            boolean resultat = estCarreMagique(tests[i]);

            System.out.println("Test " + (i + 1) + " : " + descriptions[i]);
            if (resultat) {
                System.out.println("→ Carré magique\n");
            } else {
                System.out.println("→ Pas un carré magique\n");
            }

            // Affichage de la matrice pour visualisation
            afficherMatrice(tests[i]);
            System.out.println();
        }
    }

    // Méthode utilitaire pour afficher une matrice 3x3
    private static void afficherMatrice(int[][] m) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("%4d", m[i][j]);
            }
            System.out.println();
        }
    }
}