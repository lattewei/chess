public class main {


    public static void initializeEchiquier(int[][] t) {


        for (int i = 0; i < 8; i++) {
            t[6][i] = 1;

        }
        for (int i = 0; i < 8; i++) {
            t[1][i] = -1;

        }
        t[0][0] = -4;
        t[0][7] = -4;

        t[0][1] = -2;
        t[0][6] = -2;

        t[0][2] = -3;
        t[0][5] = -3;

        t[0][3] = -9;
        t[0][4] = -10;

        t[0][0] = 4;
        t[0][7] = 4;

        t[0][1] = 2;
        t[0][6] = 2;

        t[0][2] = 3;
        t[0][5] = 3;

        t[0][4] = 9;
        t[0][3] = 10;

    }

    public static void main (String[] args) {

        int[][] echiquier = new int[8][8];

        for (int i = 0; i < echiquier.length; i++) {

            for (int j = 0; j < echiquier[i].length; j++) {

                System.out.print(echiquier[i][j]);
            }
            System.out.println();

        }


    }










}