package ex05;

public class PermutationCirculaire {

    /**
     * Vérifie si le tableau t est une permutation circulaire de 1 à n.
     * C'est-à-dire : contient exactement les entiers 1 à n une seule fois,
     * et correspond à une rotation du tableau [1, 2, ..., n].
     *
     * @param t tableau d'entiers non null, de taille n >= 1
     * @return true si t est une permutation circulaire valide, false sinon
     */
    public static boolean estPermutationCirculaire(int[] t) {
        if (t == null || t.length == 0) {
            return false; // selon la précondition, on peut considérer false
        }

        int n = t.length;

        // Étape 1 : Vérifier que t est une permutation de 1 à n
        // (pas de doublons, pas de valeurs hors [1,n])
        boolean[] vu = new boolean[n + 1]; // indice 0 inutilisé

        for (int x : t) {
            if (x < 1 || x > n) {
                return false; // valeur hors intervalle
            }
            if (vu[x]) {
                return false; // doublon détecté
            }
            vu[x] = true;
        }

        // À ce stade, tous les 1 à n sont présents exactement une fois

        // Étape 2 : Trouver la position du 1
        int posUn = -1;
        for (int i = 0; i < n; i++) {
            if (t[i] == 1) {
                posUn = i;
                break;
            }
        }
        // Normalement, 1 est forcément présent (étape 1), mais par sécurité :
        if (posUn == -1) {
            return false;
        }

        // Étape 3 : Vérifier l'ordre circulaire à partir de la position du 1
        for (int k = 0; k < n; k++) {
            int indiceCourant = (posUn + k) % n;
            int valeurAttendue = k + 1; // on attend 1, puis 2, puis 3, ..., n

            if (t[indiceCourant] != valeurAttendue) {
                return false;
            }
        }

        // Tout est bon !
        return true;
    }

    // ======================== TESTS ========================

    public static void main(String[] args) {
        // Tableau de tests
        int[][] tests = {
                {1},                          // true
                {1, 2, 3, 4, 5},              // true
                {2, 3, 4, 5, 1},              // true
                {3, 4, 5, 1, 2},              // true
                {4, 5, 1, 2, 3},              // true
                {5, 1, 2, 3, 4},              // true
                {3, 1, 2, 4, 5},              // false (mauvais ordre)
                {2, 1, 3, 4, 5},              // false
                {4, 1, 2, 3, 5},              // false
                {0, 1, 2, 3, 4},              // false (0 hors intervalle)
                {1, 2, 2, 3, 4},              // false (doublon 2)
                {1, 2, 3, 4, 6},              // false (6 hors intervalle)
                {1, 3, 2, 4, 5},              // false (mauvais ordre)
        };

        String[] descriptions = {
                "[1]",
                "[1,2,3,4,5]",
                "[2,3,4,5,1]",
                "[3,4,5,1,2]",
                "[4,5,1,2,3]",
                "[5,1,2,3,4]",
                "[3,1,2,4,5] (mauvais ordre)",
                "[2,1,3,4,5]",
                "[4,1,2,3,5]",
                "[0,1,2,3,4] (0 invalide)",
                "[1,2,2,3,4] (doublon)",
                "[1,2,3,4,6] (6 invalide)",
                "[1,3,2,4,5] (mauvais ordre)"
        };

        System.out.println("Tests de estPermutationCirculaire :\n");
        for (int i = 0; i < tests.length; i++) {
            boolean resultat = estPermutationCirculaire(tests[i]);
            System.out.printf("%-35s → %s%n", descriptions[i], resultat ? "true" : "false");
        }

        // Test supplémentaire : tableau vide
        System.out.print("\nTableau vide [] → ");
        System.out.println(estPermutationCirculaire(new int[]{})); // false
    }
}