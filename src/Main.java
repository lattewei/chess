import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        int[][] echiquier = new int[8][8];
        Scanner sc = new Scanner(System.in);
        String coordinate;
        int ligneDepart, colonneDepart, ligneArrivee, colonneArrivee;

        int[][] directions;

        Affichage.clear();
        Initialisation.initialiserEchiquier(echiquier);

        Affichage.afficherEchiquier(echiquier);

        int[] posDepart = new int[2];
        int[] posArrivee = new int[2];

        boolean enCours = true;

        boolean blanc = true;
        Affichage.afficherTour(blanc);
        blanc = !blanc;


        while (enCours) {


            Mouvement.deplacerPiece(echiquier, Utilisateur.saisirCoup(sc));

            Affichage.clear();
            Affichage.afficherEchiquier(echiquier);

            Affichage.afficherTour(blanc);
            blanc = !blanc;


        }
    }
}