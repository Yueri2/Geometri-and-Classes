package geometri;

import geometry.EquilateralTriangle;
import geometry.Point;
import geometry.Triangle;
import org.junit.jupiter.api.*;

public class EquilateralTriangleTest {
    private Point testVertex1;
    private double testSideLength;
    private EquilateralTriangle testTriangle;

    @BeforeEach
    public void setup() {
        // pythagoras triangle
        testVertex1 = new Point(0,0);
        testSideLength = 4.0;
        testTriangle = new EquilateralTriangle(testVertex1, testSideLength);
    }

    @Test
    public void EquilateralTriangleTest() {

        EquilateralTriangle testTriangle = new EquilateralTriangle(new Point(0,0), 4.0);

        Assertions.assertEquals(12.0, testTriangle.getGeometriCircumference(), "The circumference was wrong");
    }

    @Test
    public void testGetTriangleCircumference() {
        double expected = (3 + 4 + 5); // 12 l.e
        double actual = testTriangle.getGeometriCircumference();
        Assertions.assertEquals(expected, actual, "The given double did not match the actual double");
    }

    @Test
    public void testGetTriangleArea() {
        double expected = 6;
        double actual = testTriangle.getGeometriArea();
        Assertions.assertEquals(expected, actual, "The given area did not match the actual area");
    }

    @Test
    public void testCheckUniformTriangle() {
        Triangle congurentTriangle = new EquilateralTriangle(testVertex1, testSideLength);
        boolean expected = true;
        boolean actual = testTriangle.checkUniformTriangle(congurentTriangle);
        Assertions.assertEquals(expected, actual, "Boolean values do not match");
    }

    @Test
    public void testCheckCongurentTriangle() {
        Triangle congurentTriangle = new EquilateralTriangle(testVertex1, testSideLength);
        boolean expected = true;
        boolean actual = testTriangle.checkCongurentriangle(congurentTriangle);
        Assertions.assertEquals(expected, actual, "Boolean values do not match");
    }

    @Test
    public void testMovetriangle() {
        Point testVertex1 = new Point(1,1);
        testSideLength = 4.0;
        Triangle expected = new EquilateralTriangle(testVertex1, testSideLength);
        testTriangle.moveGeometry(1, 1);
        Assertions.assertEquals(expected.toString(), testTriangle.toString(), "The triangle ended up in the wrong position");
    }
}
