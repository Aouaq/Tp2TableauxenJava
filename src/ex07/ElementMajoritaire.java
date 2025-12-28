package ex07;

import java.util.HashMap;
import java.util.Map;

public class ElementMajoritaire {

    /**
     * Retourne l'élément majoritaire du tableau t s'il existe
     * (apparaît strictement plus de n/2 fois).
     * Retourne -1 sinon.
     *
     * Algorithme optimal : Boyer-Moore Voting Algorithm
     * Complexité : O(n) temps, O(1) espace
     *
     * @param t tableau d'entiers
     * @return élément majoritaire ou -1
     */
    public static int elementMajoritaire(int[] t) {
        if (t == null || t.length == 0) {
            return -1;
        }

        // Étape 1 : Phase de vote (trouver un candidat)
        int candidat = t[0];
        int compteur = 1;

        for (int i = 1; i < t.length; i++) {
            if (compteur == 0) {
                candidat = t[i];
                compteur = 1;
            } else if (t[i] == candidat) {
                compteur++;
            } else {
                compteur--;
            }
        }

        // Étape 2 : Vérification du candidat (indispensable !)
        int occurrences = 0;
        for (int x : t) {
            if (x == candidat) {
                occurrences++;
            }
        }

        if (occurrences > t.length / 2) {
            return candidat;
        } else {
            return -1;
        }
    }

    // =====================================================================
    // Version alternative pédagogique : avec HashMap (O(n) temps, O(k) espace)
    // =====================================================================
    public static int elementMajoritaireNaif(int[] t) {
        if (t == null || t.length == 0) {
            return -1;
        }

        Map<Integer, Integer> frequences = new HashMap<>();

        for (int x : t) {
            frequences.put(x, frequences.getOrDefault(x, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : frequences.entrySet()) {
            if (entry.getValue() > t.length / 2) {
                return entry.getKey();
            }
        }

        return -1;
    }

    // ======================== TESTS ========================

    public static void main(String[] args) {
        int[][] tests = {
                {3, 3, 4, 3, 5},                  // → 3
                {2, 2, 1, 2, 3, 2, 2},            // → 2
                {1, 1, 1, 1},                     // → 1
                {7},                              // → 7
                {1, 2, 3, 4},                     // → -1
                {1, 2, 2, 3},                     // → -1
                {1, 1, 2, 2},                     // → -1
                {-1, -1, -1, 2, 3},               // → -1
                {-2, -2, -2, -2, 1, 3},           // → -2
                {5, 5, 5, 5, 5, 5, 5},            // → 5 (7 fois > 7/2=3.5)
                {1, 3, 3, 1, 3},                  // → 3 (3 fois, n=5 → 3 > 2.5)
                {},                               // → -1 (tableau vide)
        };

        String[] descriptions = {
                "[3, 3, 4, 3, 5]",
                "[2, 2, 1, 2, 3, 2, 2]",
                "[1, 1, 1, 1]",
                "[7]",
                "[1, 2, 3, 4]",
                "[1, 2, 2, 3]",
                "[1, 1, 2, 2]",
                "[-1, -1, -1, 2, 3]",
                "[-2, -2, -2, -2, 1, 3]",
                "[5, 5, 5, 5, 5, 5, 5]",
                "[1, 3, 3, 1, 3]",
                "[] (vide)"
        };

        System.out.println("=== Tests de l'élément majoritaire (Boyer-Moore) ===\n");

        for (int i = 0; i < tests.length; i++) {
            int[] t = tests[i];
            int resultat = elementMajoritaire(t);
            int resultatNaif = elementMajoritaireNaif(t);

            System.out.printf("%-40s → %2d  (naïf : %2d)%n",
                    descriptions[i], resultat, resultatNaif);
        }
    }
}