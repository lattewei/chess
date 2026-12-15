public class afficherEchiquier {

    public static void afficherEchiquier(int[][] t) {
        String colonnes = "abcdefgh";
        String fond;

        // en-tête en haut
        System.out.print("  ");
        for (int j = 0; j < 8; j++) {
            System.out.print(" " + colonnes.charAt(j) + " "); // permet d'afficher les lettres des coordonnées
        }
        System.out.println();


        for (int i = 0; i < t.length; i++) {


            System.out.print((8 - i) + " ");

            for (int j = 0; j < t[i].length; j++) {



                if ((i + j) % 2 == 0) {
                    fond = "\033[107m";   // light
                } else {
                    fond = "\033[100m";   // dark
                }



                System.out.print(fond + " ");
                afficherPiece.afficherPiece(t[i][j]);
                System.out.print(" \033[0m");
            }

            // numéro de la rangée à droite
            System.out.print(" " + (8 - i));
            System.out.println();
        }

        // en-tête en bas
        System.out.print("  ");
        for (int j = 0; j < 8; j++) {
            System.out.print(" " + colonnes.charAt(j) + " ");
        }
        System.out.println();
    }

    public static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

}