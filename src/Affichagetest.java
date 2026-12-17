import static org.junit.Assert.assertArrayEquals;

import org.junit.Test;



public class Affichagetest {

    @Test
    public void convertir() {

        assertArrayEquals(new int[]{6, 4}, Affichage.convertir("e2"));
        assertArrayEquals(new int[]{-1, -1}, Affichage.convertir("z8"));
        assertArrayEquals(new int[]{-1, -1}, Affichage.convertir(""));
        assertArrayEquals(new int[]{-1, -1}, Affichage.convertir("aaaaaaaaaaaaaaa"));
        assertArrayEquals(new int[]{0, 0}, Affichage.convertir("a8"));
        assertArrayEquals(new int[]{0, 7}, Affichage.convertir("h8"));
        assertArrayEquals(new int[]{7, 0}, Affichage.convertir("a1"));


    }

}
