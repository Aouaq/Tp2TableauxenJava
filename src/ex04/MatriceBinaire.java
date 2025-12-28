package ex04;


public class MatriceBinaire {

    // Classe interne pour stocker le résultat
    static class Rectangle {
        int top;
        int left;
        int bottom;
        int right;
        int area;

        @Override
        public String toString() {
            return "Rectangle [top=" + top + ", left=" + left +
                    ", bottom=" + bottom + ", right=" + right +
                    ", area=" + area + "]";
        }
    }

    /**
     * Retourne le plus grand rectangle de 1s dans la matrice binaire m
     * avec ses coordonnées et son aire.
     */
    public static Rectangle trouverMaxRectangle(int[][] m) {
        if (m == null || m.length == 0 || m[0].length == 0) {
            return new Rectangle(); // area = 0 par défaut
        }

        int rows = m.length;
        int cols = m[0].length;

        // Matrice des hauteurs : nombre de 1 consécutifs vers le haut
        int[][] heights = new int[rows][cols];

        // Construction des hauteurs
        for (int j = 0; j < cols; j++) {
            heights[0][j] = m[0][j];
        }
        for (int i = 1; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (m[i][j] == 1) {
                    heights[i][j] = heights[i-1][j] + 1;
                } else {
                    heights[i][j] = 0;
                }
            }
        }

        Rectangle best = new Rectangle();
        best.area = 0;

        // Pour chaque ligne, traiter l'histogramme correspondant
        for (int i = 0; i < rows; i++) {
            Rectangle current = largestRectangleInHistogram(heights[i], i);
            if (current.area > best.area) {
                best = current;
            }
        }

        return best;
    }

    /**
     * Calcule le plus grand rectangle dans l'histogramme donné (hauteurs d'une ligne)
     * et retourne les coordonnées dans la matrice originale.
     * bottom est la ligne courante i.
     */
    private static Rectangle largestRectangleInHistogram(int[] hist, int bottom) {
        int n = hist.length;
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        Rectangle best = new Rectangle();
        best.area = 0;

        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : hist[i]; // sentinelle à la fin

            while (!stack.isEmpty() && hist[stack.peek()] > h) {
                int height = hist[stack.pop()];
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                int width = right - left - 1;
                int area = height * width;

                if (area > best.area) {
                    best.area = area;
                    best.top = bottom - height + 1;
                    best.bottom = bottom;
                    best.left = left + 1;     // colonne de début
                    best.right = right - 1;   // colonne de fin
                }
            }
            stack.push(i);
        }

        return best;
    }

    // ======================== TESTS ========================

    public static void main(String[] args) {
        // Test 1 : matrice de l'exemple dans l'énoncé
        int[][] m1 = {
                {0, 1, 1, 0, 1},
                {1, 1, 1, 1, 0},
                {1, 1, 1, 1, 0},
                {1, 1, 0, 0, 1}
        };
        System.out.println("Matrice 1 :");
        afficherResultat(trouverMaxRectangle(m1));

        // Test 2 : matrice donnée dans votre code naïf
        int[][] m2 = {
                {1, 1, 0, 1},
                {1, 1, 1, 1},
                {0, 1, 1, 1}
        };
        System.out.println("\nMatrice 2 :");
        afficherResultat(trouverMaxRectangle(m2));

        // Test 3 : tout à 1
        int[][] m3 = {
                {1, 1, 1},
                {1, 1, 1},
                {1, 1, 1}
        };
        System.out.println("\nMatrice tout à 1 :");
        afficherResultat(trouverMaxRectangle(m3));

        // Test 4 : tout à 0
        int[][] m4 = {
                {0, 0, 0},
                {0, 0, 0}
        };
        System.out.println("\nMatrice tout à 0 :");
        afficherResultat(trouverMaxRectangle(m4));

        // Test 5 : 1x1
        int[][] m5 = {{0}};
        System.out.println("\nMatrice 1x1 [0] :");
        afficherResultat(trouverMaxRectangle(m5));

        int[][] m6 = {{1}};
        System.out.println("\nMatrice 1x1 [1] :");
        afficherResultat(trouverMaxRectangle(m6));
    }

    private static void afficherResultat(Rectangle r) {
        if (r.area == 0) {
            System.out.println("Aucun rectangle de 1 trouvé (aire = 0)");
        } else {
            System.out.println(r);
        }
    }
}
