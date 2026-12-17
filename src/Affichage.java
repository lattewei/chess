public class Affichage {

    public static int[] convertir(String coordinate) {

        if (coordinate.length() < 2)  {
            int[] longueurInvalide = {-1, -1};
            return longueurInvalide;
        }

        int line = coordinate.charAt(0);
        int colonne = coordinate.charAt(1);

        if (line < 'a' || line > 'h' || colonne < '1' || colonne > '8') {
            int[] invalide = {-1, -1};
            return invalide;
        }

        int[] converted = new int[2];

        converted[0] =  8 - (colonne - '0'); // found here : https://stackoverflow.com/questions/46343616/how-can-i-convert-a-char-to-int-in-java
        converted[1] = line-'a'; // for example : 'e'-'a' return 4

        return converted;
    }

    public static void afficherPiece(int piece) {
        System.out.print("\033[30m");
        switch (piece) {

            case 0:
                System.out.print(" ");
                break;
            case 1:
                System.out.print("P");
                break;
            case 2:
                System.out.print("R");
                break;
            case 3:
                System.out.print("N");
                break;
            case 4:
                System.out.print("B");
                break;
            case 5:
                System.out.print("Q");
                break;
            case 6:
                System.out.print("K");
                break;
            case -1:
                System.out.print("p");
                break;
            case -2:
                System.out.print("r");
                break;
            case -3:
                System.out.print("n");
                break;
            case -4:
                System.out.print("b");
                break;
            case -5:
                System.out.print("q");
                break;
            case -6:
                System.out.print("k");
                break;
        }
    }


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
                Affichage.afficherPiece(t[i][j]);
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
