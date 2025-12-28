package ex08;

public class NombresAbsents {

    /**
     * Solution principale : affiche tous les entiers manquants dans [1..n]
     * en utilisant un tableau de booléens (marquage).
     * Complexité : O(n) temps, O(n) espace
     *
     * @param t tableau d'entiers de taille n, valeurs supposées dans [1..n]
     */
    public static void afficherElementsManquants(int[] t) {
        if (t == null || t.length == 0) {
            System.out.println("Tableau vide ou null");
            return;
        }

        int n = t.length;
        boolean[] vu = new boolean[n + 1]; // indice 0 inutilisé

        // Phase 1 : marquer les valeurs présentes
        for (int x : t) {
            if (x >= 1 && x <= n) {
                vu[x] = true;
            }
            // Si x hors de [1..n], on l'ignore silencieusement
        }

        // Phase 2 : afficher les valeurs non vues
        boolean auMoinsUnManquant = false;
        for (int k = 1; k <= n; k++) {
            if (!vu[k]) {
                System.out.print(k + " ");
                auMoinsUnManquant = true;
            }
        }

        if (!auMoinsUnManquant) {
            System.out.println("Aucun élément manquant");
        } else {
            System.out.println(); // nouvelle ligne après la liste
        }
    }

    // =====================================================================
    // Extension avancée : solution en place avec modification de signe
    // Complexité : O(n) temps, O(1) espace supplémentaire
    // Attention : modifie le tableau d'entrée !
    // =====================================================================
    public static void afficherElementsManquantsEnPlace(int[] t) {
        if (t == null || t.length == 0) {
            System.out.println("Tableau vide ou null");
            return;
        }

        int n = t.length;

        // Phase 1 : marquer les présences en changeant le signe
        for (int i = 0; i < n; i++) {
            int valeurAbsolue = Math.abs(t[i]);
            if (valeurAbsolue >= 1 && valeurAbsolue <= n) {
                int indice = valeurAbsolue - 1;
                if (t[indice] > 0) {
                    t[indice] = -t[indice]; // marquer comme vu (négatif)
                }
                // si déjà négatif, on ne touche pas (déjà vu)
            }
        }

        // Phase 2 : les indices où t[i] est positif correspondent à i+1 manquant
        boolean auMoinsUnManquant = false;
        for (int i = 0; i < n; i++) {
            if (t[i] > 0) { // pas marqué
                System.out.print((i + 1) + " ");
                auMoinsUnManquant = true;
            }
        }

        if (!auMoinsUnManquant) {
            System.out.println("Aucun élément manquant");
        } else {
            System.out.println();
        }

        // Optionnel : restaurer les signes originaux si nécessaire
        // for (int i = 0; i < n; i++) {
        //     t[i] = Math.abs(t[i]);
        // }
    }

    // ======================== TESTS ========================

    public static void main(String[] args) {
        int[][] tests = {
                {1, 3, 3, 5},             // n=4 → mais on prend n=5 ? → manquants 2,4 (on ajuste)
                {1, 3, 3, 5, 2},          // n=5 → tous présents
                {3, 3, 3},                // n=3 → manquants 1 2
                {1, 1, 1, 1},             // n=4 → manquants 2 3 4
                {4, 2, 2, 1, 5},          // n=5 → manquant 3
                {1},                      // n=1 → aucun
                {1, 2, 3, 4},             // n=4 → aucun
                {6, 2, 3, 4},             // n=4 → 6 ignoré → manquant 1
                {1, 2, 3, 0},             // n=4 → 0 ignoré → manquant 4
        };

        String[] descriptions = {
                "[1, 3, 3, 5] (n=4, mais taille=4 → suppose [1..4]) → manquant 2 4",
                "[1, 3, 3, 5, 2] (n=5) → aucun",
                "[3, 3, 3] (n=3) → 1 2",
                "[1, 1, 1, 1] (n=4) → 2 3 4",
                "[4, 2, 2, 1, 5] (n=5) → 3",
                "[1] (n=1) → aucun",
                "[1, 2, 3, 4] (n=4) → aucun",
                "[6, 2, 3, 4] (n=4, 6 hors intervalle) → 1",
                "[1, 2, 3, 0] (n=4, 0 ignoré) → 4"
        };

        System.out.println("=== Solution avec tableau de booléens ===\n");
        for (int i = 0; i < tests.length; i++) {
            System.out.println("Tableau : " + descriptions[i]);
            System.out.print("Manquants : ");
            afficherElementsManquants(tests[i]);
            System.out.println();
        }

        System.out.println("\n=== Solution en place (modification de signe) ===\n");
        for (int i = 0; i < tests.length; i++) {
            int[] copie = tests[i].clone(); // pour ne pas détruire les originaux
            System.out.println("Tableau original : " + java.util.Arrays.toString(copie));
            System.out.print("Manquants : ");
            afficherElementsManquantsEnPlace(copie);
            System.out.println("Tableau modifié : " + java.util.Arrays.toString(copie));
            System.out.println();
        }
    }
}