package geometri;

import org.junit.jupiter.api.*;

public class TriangleTest {
    private Point vertex1;
    private Point vertex2;
    private Point vertex3;
    private Triangle testTriangle;

    @BeforeEach
    public void setup() {
        // pythagoras triangle
        vertex1 = new Point(0,0);
        vertex2 = new Point(4, 0);
        vertex3 = new Point(4, 3);
        testTriangle = new Triangle(vertex1, vertex2, vertex3);
    }

    @Test
    public void testCalculateTriangleCircumference() {
        double expected = (3 + 4 + 5); // 12 l.e
        double actual = testTriangle.calculateTriangleCircumference();
        Assertions.assertEquals(expected, actual, "The given double did not match the actual double");
    }
}