public class main {


    public static void initializeEchiquier(String[][] t) {

        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                t[i][j] = "█  ";
            }
        }

        for (int i = 0; i < 8; i++) {
            t[6][i] = "WP ";

        }
        for (int i = 0; i < 8; i++) {
            t[1][i] = "BP ";

        }
        t[0][0] = "BR ";
        t[0][7] = "BR ";

        t[0][1] = "BN ";
        t[0][6] = "BN ";

        t[0][2] = "BB ";
        t[0][5] = "BB ";

        t[0][3] = "Q ";
        t[0][4] = "K ";

        t[7][0] = "BR ";
        t[7][7] = "BR ";

        t[7][1] = "BN ";
        t[7][6] = "BN ";

        t[7][2] = "BB ";
        t[7][5] = "BB ";

        t[7][3] = "Q ";
        t[7][4] = "K ";

    }

    public static void main (String[] args) {

        String[][] echiquier = new String[8][8];




        for (int i = 0; i < echiquier.length; i++) {

            for (int j = 0; j < echiquier[i].length; j++) {

                System.out.print(echiquier[i][j]);
            }
            System.out.println();

        }


    }










}