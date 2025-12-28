package ex06;

public class Kadane {

    /**
     * Retourne la somme maximale d'une sous-suite contiguë
     * en utilisant l'algorithme de Kadane (O(n)).
     *
     * @param t tableau d'entiers (peut contenir des positifs, négatifs, zéros)
     * @return la somme maximale d'un segment contigu
     */
    public static int maxSubarraySum(int[] t) {
        if (t == null || t.length == 0) {
            throw new IllegalArgumentException("Le tableau ne doit pas être null ou vide");
        }

        int currentSum = t[0];
        int maxSum = t[0];

        for (int i = 1; i < t.length; i++) {
            currentSum = Math.max(t[i], currentSum + t[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    // =========================================================================
    // Version enrichie : retourne aussi les indices du segment optimal
    // =========================================================================

    /**
     * Classe pour stocker le résultat détaillé
     */
    public static class Resultat {
        public int sommeMax;
        public int debut;
        public int fin;

        @Override
        public String toString() {
            return "Somme maximale = " + sommeMax +
                    ", sous-suite de l'indice " + debut + " à " + fin;
        }
    }

    /**
     * Version étendue de Kadane qui retourne la somme et les indices
     * du sous-tableau de somme maximale.
     */
    public static Resultat maxSubarrayAvecIndices(int[] t) {
        if (t == null || t.length == 0) {
            throw new IllegalArgumentException("Le tableau ne doit pas être null ou vide");
        }

        int currentSum = t[0];
        int maxSum = t[0];

        int currentStart = 0;     // début de la sous-suite courante
        int bestStart = 0;
        int bestEnd = 0;

        for (int i = 1; i < t.length; i++) {
            // Si on recommence à i, la nouvelle sous-suite commence à i
            if (t[i] > currentSum + t[i]) {
                currentSum = t[i];
                currentStart = i;
            } else {
                currentSum = currentSum + t[i];
            }

            // Mise à jour du meilleur résultat trouvé
            if (currentSum > maxSum) {
                maxSum = currentSum;
                bestStart = currentStart;
                bestEnd = i;
            }
        }

        Resultat res = new Resultat();
        res.sommeMax = maxSum;
        res.debut = bestStart;
        res.fin = bestEnd;
        return res;
    }

    // ======================== TESTS ========================

    public static void main(String[] args) {
        int[][] tests = {
                {-2, 1, -3, 4, -1, 2, 1, -5, 4},   // → 6
                {1, 2, 3, 4},                     // → 10
                {-1, -2, -3, -4},                 // → -1
                {5},                              // → 5
                {-7},                             // → -7
                {-2, -1, 3, 4, -5},               // → 7 (3+4)
                {1, -1, 1, -1, 1},                // → 1
                {-2, -3, -1, -5, -6},             // → -1
                {0, 5, -1, 10, -2, 8},            // → 20 (5 + -1 + 10 + -2 + 8)
        };

        String[] descriptions = {
                "[-2, 1, -3, 4, -1, 2, 1, -5, 4]",
                "[1, 2, 3, 4]",
                "[-1, -2, -3, -4]",
                "[5]",
                "[-7]",
                "[-2, -1, 3, 4, -5]",
                "[1, -1, 1, -1, 1]",
                "[-2, -3, -1, -5, -6]",
                "[0, 5, -1, 10, -2, 8]"
        };

        System.out.println("=== Tests de l'algorithme de Kadane ===\n");

        for (int i = 0; i < tests.length; i++) {
            int[] t = tests[i];

            // Version simple
            int sommeSimple = maxSubarraySum(t);

            // Version avec indices
            Resultat res = maxSubarrayAvecIndices(t);

            System.out.println("Tableau : " + descriptions[i]);
            System.out.println("Somme maximale (simple) : " + sommeSimple);
            System.out.println(res);

            // Affichage de la sous-suite elle-même
            System.out.print("Sous-suite : ");
            for (int j = res.debut; j <= res.fin; j++) {
                System.out.print(t[j] + (j < res.fin ? ", " : ""));
            }
            System.out.println("\n");
        }
    }
}