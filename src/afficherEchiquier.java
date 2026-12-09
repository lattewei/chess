public class afficherEchiquier {

    public static void afficherEchiquier(int[][] t) {

        for (int i = 0; i < t.length; i++) {

            for (int j = 0; j < t[i].length; j++) {

                afficherPiece.afficherPiece(t[i][j]);
                }
                System.out.print(" ");
            }
            System.out.println();
        }


    }
}
