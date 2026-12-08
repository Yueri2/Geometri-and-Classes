ackage geometri;

import geometry.RightAngledTriangle;
import geometry.Point;
import geometry.Triangle;
import org.junit.jupiter.api.*;

public class TriangleTest {
    private double testCathetus1;
    private double testCathetus2;
    private RightAngledTriangle rightAngledTriangle;

    @BeforeEach
    public void setup() {
        // pythagoras triangle
        Point testVertex1 = new Point(1,1);
        testCathetus1 = 3.0;
        testCathetus2 = 4.0;testTriangle = new RightAngledTriangle(testVertex1, testCathetus1, testCathetus2);
    }

    @Test
    public void EquilateralTriangleTest() {

        EquilateralTriangle testTriangle = new EquilateralTriangle(new Point(0,0), 4.0);

        Assertions.assertEquals(12.0, testTriangle.getGeometriCircumference(), "The circumference was wrong");
    }
}
