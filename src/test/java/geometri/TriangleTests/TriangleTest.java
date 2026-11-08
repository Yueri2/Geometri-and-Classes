package geometri.TriangleTests;

import geometri.Point;
import geometri.TriangleClasses.Triangle;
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
    public void testGetTriangleCircumference() {
        double expected = (3 + 4 + 5); // 12 l.e
        double actual = testTriangle.getTriangleCircumference();
        Assertions.assertEquals(expected, actual, "The given double did not match the actual double");
    }

    @Test
    public void testGetTriangleArea() {
        double expected = 6;
        double actual = testTriangle.getTriangleArea();
        Assertions.assertEquals(expected, actual, "The given area did not match the actual area");
    }

    @Test
    public void testCheckUniformTriangle() {
        Triangle congurentTriangle = new Triangle(vertex1, vertex2, vertex3);
        boolean expected = true;
        boolean actual = testTriangle.checkUniformTriangle(congurentTriangle);
        Assertions.assertEquals(expected, actual, "Boolean values do not match");
    }

    @Test
    public void testCheckCongurentTriangle() {
        Triangle congurentTriangle = new Triangle(vertex1, vertex2, vertex3);
        boolean expected = true;
        boolean actual = testTriangle.checkCongurentriangle(congurentTriangle);
        Assertions.assertEquals(expected, actual, "Boolean values do not match");
    }

    @Test
    public void testMovetriangle() {
        Point testVertex1 = new Point(1,1);
        Point testVertex2 = new Point(5,1);
        Point testVertex3 = new Point(5,4);
        Triangle expected = new Triangle(testVertex1, testVertex2, testVertex3);
        Triangle actual = testTriangle.moveTriangle(1, 1);
        Assertions.assertEquals(expected.toString(), actual.toString(), "The triangle ended up in the wrong position");
    }
}