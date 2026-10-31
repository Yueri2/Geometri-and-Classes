package geometri;

import org.junit.jupiter.api.*;

public class PointTest {
    private Point point;

    @BeforeEach
    public void setup() {
        point = new Point(3, 4);
    }

    @Test
    public void testMovePoint() {
        point.movePoint(1, -2);
        Point expected = new Point(4, 2);
        Assertions.assertEquals(expected.getX(), point.getX(), "X coordiant not correct");
        Assertions.assertEquals(expected.getY(), point.getY(), "Y coordiant not correct");
    }

    @Test
    public void testGetDistanceFromOrigo() {
        double expected = 5;
        double actual = point.getDistanceFromOrigo();
        Assertions.assertEquals(expected, actual, "The distance is incorrect");
    }
}
