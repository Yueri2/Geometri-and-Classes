package geometri;

import geometry.Point;
import org.junit.jupiter.api.*;

public class PointTest {
    private Point point;
    private Point point2;

    @BeforeEach
    public void setup() {
        point = new Point(3, 4);
        point2 = new Point(-3, -4);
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
        double expectedPoint1 = 5;
        double actualPoint1 = point.getDistanceFromOrigo();
        Assertions.assertEquals(expectedPoint1, actualPoint1, "The distance is incorrect");

        double expectedPoint2 = 5;
        double actualPoint2 = point2.getDistanceFromOrigo();
        Assertions.assertEquals(expectedPoint2, actualPoint2, "The distance is incorrect");
    }
}
