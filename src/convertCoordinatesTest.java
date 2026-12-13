import static org.junit.Assert.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.Test;



public class convertCoordinatesTest {

    @Test
    public void convertir() {

        assertArrayEquals(new int[]{6, 4}, convertCoordinates.convertir("e2"));
        assertArrayEquals(new int[]{-1, -1}, convertCoordinates.convertir("z8"));
        assertArrayEquals(new int[]{-1, -1}, convertCoordinates.convertir(""));
        assertArrayEquals(new int[]{-1, -1}, convertCoordinates.convertir("aaaaaaaaaaaaaaa"));
        assertArrayEquals(new int[]{0, 0}, convertCoordinates.convertir("a8"));
        assertArrayEquals(new int[]{0, 7}, convertCoordinates.convertir("h8"));
        assertArrayEquals(new int[]{7, 0}, convertCoordinates.convertir("a1"));


    }

}
