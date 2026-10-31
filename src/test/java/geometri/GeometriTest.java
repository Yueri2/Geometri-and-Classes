package geometri;
import org.junit.jupiter.api.*;

public class GeometriTest {
    private Point point1;
    private Point point2;
    private Line line1;

    @BeforeEach
    public void setup() {
        point1 = new Point (3, 4);
        point2 = new Point (0, 0);
        line1 = new Line (point1, point2);
    }

    @Test
    public void testGetLineLength() {
        double expected = 5;
        double actual = line1.getLineLength();
        Assertions.assertEquals(expected, actual, "The length is incorrect");
    }

    @Test
    public void testExtendLineByScalar() {
        Line testLine = new Line(new Point(1,1), new Point(2,2));
        testLine.extendLineByScalar(2);

        Assertions.assertEquals(1.0, testLine.getStartpoint().getX(), "X coordiant  in StartPoint not correct");
        Assertions.assertEquals(1.0, testLine.getStartpoint().getY(), "Y coordiant in Startpoint not correct");
        Assertions.assertEquals(3.0, testLine.getEndPoint().getX(), "X coordiant in Endpoint not correct");
        Assertions.assertEquals(3.0, testLine.getEndPoint().getY(), "Y coordiant in Endpoint not correct");
    }

    @Test
    public void testIsLineParallel() {
        Line parallelLine1 = new Line(new Point(1, 1), new Point(3, 3));
        Line parallelLine2 = new Line(new Point(0, 1), new Point(2, 3));
        boolean expected = true;
        boolean actual = Line.isParallel(parallelLine1, parallelLine2);

        Assertions.assertEquals(expected, actual, "They are not Parallel");
    }


}
