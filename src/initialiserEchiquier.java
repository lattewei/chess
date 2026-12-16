public class initialiserEchiquier {

    public static void initializeEchiquier(int[][] t) {


        for (int i = 0; i < 8; i++) {
            t[6][i] = 1;

        }
        for (int i = 0; i < 8; i++) {
            t[1][i] = -1;

        }

        t[0][0] = -2; // rook
        t[0][7] = -2;

        t[0][1] = -3; // knight
        t[0][6] = -3;

        t[0][2] = -4; // bishop
        t[0][5] = -4;

        t[0][3] = -5; // queen
        t[0][4] = -6; // king

        t[7][0] = 2;
        t[7][7] = 2;

        t[7][1] = 3;
        t[7][6] = 3;

        t[7][2] = 4;
        t[7][5] = 4;

        t[7][3] = 5;
        t[7][4] = 6;

    }

}
