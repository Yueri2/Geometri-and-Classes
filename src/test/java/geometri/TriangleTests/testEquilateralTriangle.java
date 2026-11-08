package geometri.TriangleTests;

import geometri.Point;
import geometri.TriangleClasses.EquilateralTriangle;
import org.junit.jupiter.api.*;

public class testEquilateralTriangle {

    @BeforeEach
    public void setup() {

    }

    @Test
    public void testEquilateralTriangle() {

        EquilateralTriangle testTriangle = new EquilateralTriangle(new Point(0,0), 4.0);

        Assertions.assertEquals(12.0, testTriangle.getTriangleCircumference(), "The circumference was wrong");
    }
}
