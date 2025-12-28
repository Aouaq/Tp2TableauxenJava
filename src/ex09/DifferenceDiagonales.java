package ex09;

public class DifferenceDiagonales {

    /**
     * Calcule les sommes des deux diagonales d'une matrice carrée,
     * affiche les résultats détaillés et retourne la valeur absolue
     * de la différence entre ces deux sommes.
     *
     * @param m matrice carrée n x n d'entiers
     * @return |sommePrincipale - sommeSecondaire|
     */
    public static int differenceDiagonales(int[][] m) {
        if (m == null || m.length == 0) {
            System.out.println("Matrice vide ou null.");
            return 0;
        }

        int n = m.length;

        // Vérification que la matrice est bien carrée
        for (int i = 0; i < n; i++) {
            if (m[i] == null || m[i].length != n) {
                throw new IllegalArgumentException("La matrice doit être carrée et non déchiquetée.");
            }
        }

        int sommePrincipale = 0;
        int sommeSecondaire = 0;

        // Une seule boucle suffit : on parcourt les lignes
        for (int i = 0; i < n; i++) {
            sommePrincipale += m[i][i];                // diagonale principale : (i,i)
            sommeSecondaire += m[i][n - 1 - i];        // diagonale secondaire : (i, n-1-i)
        }

        int difference = sommePrincipale - sommeSecondaire;
        int absDiff = Math.abs(difference);

        // Affichage clair des résultats
        System.out.println("Somme de la diagonale principale : " + sommePrincipale);
        System.out.println("Somme de la diagonale secondaire : " + sommeSecondaire);
        System.out.println("Valeur absolue de la différence   : " + absDiff);

        return absDiff;
    }

    // ======================== TESTS ========================

    public static void main(String[] args) {
        // Test 1 : matrice 3x3 classique
        int[][] m1 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("=== Test 1 : matrice 3x3 classique ===");
        differenceDiagonales(m1);
        System.out.println();

        // Test 2 : matrice avec valeurs variées
        int[][] m2 = {
                {1, 3, 5},
                {2, 4, 6},
                {7, 8, 9}
        };
        System.out.println("=== Test 2 : valeurs variées ===");
        differenceDiagonales(m2);
        System.out.println();

        // Test 3 : matrice 1x1
        int[][] m3 = {{5}};
        System.out.println("=== Test 3 : matrice 1x1 ===");
        differenceDiagonales(m3);
        System.out.println();

        // Test 4 : matrice 2x2 avec négatifs
        int[][] m4 = {
                {-1, 2},
                {3, -4}
        };
        System.out.println("=== Test 4 : valeurs négatives ===");
        differenceDiagonales(m4);
        System.out.println();

        // Test 5 : matrice 4x4 plus grande
        int[][] m5 = {
                {10, 20, 30, 40},
                {15, 25, 35, 45},
                {27, 29, 37, 48},
                {32, 33, 39, 50}
        };
        System.out.println("=== Test 5 : matrice 4x4 ===");
        differenceDiagonales(m5);
    }
}