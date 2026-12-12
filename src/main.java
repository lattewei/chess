import java.util.Scanner;

public class main {

    public static void main (String[] args) {

        int[][] echiquier = new int[8][8];
        Scanner sc = new Scanner(System.in);
        String coordinate;
        int ligneDepart, colonneDepart, ligneArrivee, colonneArrivee;

        initialiserEchiquier.initializeEchiquier(echiquier);

        afficherEchiquier.afficherEchiquier(echiquier);

        int[] posDepart = new int[2];
        int[] posArrivee = new int[2];
        do {
            System.out.println("Entrez la première coordonnée");
            coordinate = sc.nextLine();


            posDepart = convertCoordinates.convertir(coordinate);
            ligneDepart = posDepart[0];
            colonneDepart = posDepart[1];

        } while (posDepart[0] == -1 || posDepart[1] == -1);

        do {

            System.out.println("Entrez la deuxième coordonnée");
            coordinate = sc.nextLine();

            posArrivee = convertCoordinates.convertir(coordinate);
            ligneArrivee = posArrivee[0];
            colonneArrivee = posArrivee[1];
        } while (posArrivee[0] == -1 || posArrivee[1] == -1);



    }
}