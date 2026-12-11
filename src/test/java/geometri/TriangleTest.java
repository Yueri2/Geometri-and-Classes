package geometri;

import geometry.IsoscelesTriangle;
import geometry.Point;
import geometry.RightAngledTriangle;
import org.junit.jupiter.api.*;

public class TriangleTest {
    private RightAngledTriangle rightAngledTriangle;
    private IsoscelesTriangle isoscelesTriangle;

    @BeforeEach
    public void setup() {
        rightAngledTriangle = new RightAngledTriangle(new Point(1,1), 3.0, 4.0);
        isoscelesTriangle = new IsoscelesTriangle(new Point(0,0), 4.0, 3.0);
    }

    // Verifiera nu att hörnen på triangeln är (1, 1), (4, 1) och (1, 5). Eller liknande beroende på hur ni har skrivit in i er konstruktor.
    @Test
    public void testRightAngledTriangleProperties() {
        Assertions.assertEquals(1.0, rightAngledTriangle.getVertex1().getX(), "vertex 1 X was incorrect");
        Assertions.assertEquals(1.0, rightAngledTriangle.getVertex1().getY(), "Vertex 1 Y was incorrect");

        Assertions.assertEquals(4.0, rightAngledTriangle.getVertex2().getX(),  "Vertex 2 X was incorrect");
        Assertions.assertEquals(1.0, rightAngledTriangle.getVertex2().getY(),  "Vertex 2 Y was incorrect");

        Assertions.assertEquals(1.0, rightAngledTriangle.getVertex3().getX(),  "Vertex 3 X was incorrect");
        Assertions.assertEquals(5.0, rightAngledTriangle.getVertex3().getY(),  "Vertex 3 Y was incorrect");
    }

    // 2. Verifiera att omkretsen är 12
    @Test
    public void testRightAngledTriangleCircumference() {
        Assertions.assertEquals(12.0, rightAngledTriangle.getGeometriCircumference(), "The circumference was wrong");
    }

    // 3. Verifiera att arean är 6
    @Test
    public void testRightAngledTriangleArea() {
        Assertions.assertEquals(6.0, rightAngledTriangle.getGeometriArea(), "The area was wrong");
    }

    // 4. Anropa metoden toString() och verifiera att strängen du fått tillbaka är:
    //“(1, 1) (4, 1) (1, 5)” 	eller nu beroende på hur din toString() ser ut.
    @Test
    public void testRightAngledTriangleToString() {
        String expected = "(1.0, 1.0) (4.0, 1.0) (1.0, 5.0)";
        Assertions.assertEquals(expected, rightAngledTriangle.toString(), "toString() did not match expected output");
    }

    // Anropa till sist metoden getAngles() som bara borde finnas för RightAngledTriangle. Verifiera nu att den listan med vinklar du får tillbaka innehåller vinklarna: 90 grader, 36.8699 grader samt 53.1301 grader.
    @Test
    public void testRightAngledTriangleAngles() {
        double[] angles = rightAngledTriangle.getAngles();
        Assertions.assertEquals(3, angles.length, "Expected three angles");
        Assertions.assertTrue(checksIfRightAngle(angles, 90.0), "Missing 90 degree angle");
        Assertions.assertTrue(checksIfRightAngle(angles, 36.8699), "Missing 36.8699 degree angle");
        Assertions.assertTrue(checksIfRightAngle(angles, 53.1301), "Missing 53.1301 degree angle");
    }

    @Test
    public void testIsoscelesTriangleVertices() {
        Assertions.assertEquals(0.0, isoscelesTriangle.getVertex1().getX(), "Vertex 1 X was incorrect");
        Assertions.assertEquals(0.0, isoscelesTriangle.getVertex1().getY(), "Vertex 1 Y was incorrect");

        Assertions.assertEquals(2.0, isoscelesTriangle.getVertex2().getX(), "Vertex 2 X was incorrect");
        Assertions.assertEquals(3.0, isoscelesTriangle.getVertex2().getY(), "Vertex 2 Y was incorrect");

        Assertions.assertEquals(4.0, isoscelesTriangle.getVertex3().getX(), "Vertex 3 X was incorrect");
        Assertions.assertEquals(0.0, isoscelesTriangle.getVertex3().getY(), "Vertex 3 Y was incorrect");
    }

    @Test
    public void testIsoscelesTriangleCircumference() {
        double expected = 4.0 + 2.0 * Math.sqrt(13.0);
        Assertions.assertEquals(expected, isoscelesTriangle.getGeometriCircumference(), 0.0001, "The circumference was wrong");
    }


    @Test
    public void testIsoscelesTriangleArea() {
        Assertions.assertEquals(6.0, isoscelesTriangle.getGeometriArea(), 0.0001, "The area was wrong");
    }

    @Test
    public void testIsoscelesTriangleToString() {
        String output = isoscelesTriangle.toString();
        Assertions.assertTrue(output.contains("(0.0, 0.0)") && output.contains("(2.0, 3.0)") && output.contains("(4.0, 0.0)"),
                "toString() did not contain expected vertices");
        Assertions.assertTrue(output.contains("degrees"), "toString() should contain the base angle in degrees");
    }

    private boolean checksIfRightAngle(double[] angles, double target) {
        for (double angle : angles) {
            if (Math.abs(angle - target) < 0.001) {
                return true;
            }
        }
        return false;
    }
}
