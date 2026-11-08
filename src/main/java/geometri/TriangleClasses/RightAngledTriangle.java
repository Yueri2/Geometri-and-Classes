package geometri.TriangleClasses;

import geometri.Point;

public class RightAngledTriangle extends Triangle {

    public RightAngledTriangle(Point rightAngleVertex, double cathetus1, double cathetus2) {
        super(rightAngleVertex,
                new Point(rightAngleVertex.getX() + cathetus1, rightAngleVertex.getY()),

                new Point(rightAngleVertex.getX(), rightAngleVertex.getY() + cathetus2)
        );
    }
}
