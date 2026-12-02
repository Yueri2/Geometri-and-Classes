package geometri;
import geometry.Line;
import geometry.Point;
import org.junit.jupiter.api.*;

public class LineTest {
    private Point point1;
    private Point point2;
    private Line line;

    @BeforeEach
    public void setup() {
        point1 = new Point (-1, -1);
        point2 = new Point (2, 2);
        line = new Line (point1, point2);
    }

    @Test
    public void testGetLineLength() {
        double expected = Math.sqrt(18);
        double actual = line.getLineLength();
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

        line.extendLineByScalar(2);
        double expected = Math.sqrt(72);
        double actual = line.getLineLength();
        Assertions.assertEquals(expected, actual, "The scalar was incorrectly scaled");
    }

    @Test
    public void testIsLineParallel() {
        Line parallelLine1 = new Line(new Point(0, 0), new Point(3, 3));
        boolean expected = true;
        boolean actual = Line.isParallel(parallelLine1, line);
        Assertions.assertEquals(expected, actual, "They are not Parallel");

        Line parallelLine2 = new Line(new Point(0, 0), new Point(5, 0));
        boolean expected2 = false;
        boolean actual2 = Line.isParallel(parallelLine2, line);
        Assertions.assertEquals(expected2, actual2, "They are not Parallel");
    }


}
