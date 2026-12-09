/* les pieces sont affichées en couleur (noir ou blanc)
source : https://openclassrooms.edu/forum/sujet/java-hello-world-en-couleur
 */


public class afficherPiece {

    public static void afficherPiece(int piece) {

        switch (piece) {

            case 0:
                System.out.print(".");
                break;
            case 2:
                System.out.print("\033[31m" + "R");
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
