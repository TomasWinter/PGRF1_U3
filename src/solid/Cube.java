package solid;

import transforms.Point3D;
import transforms.Vec3D;

public class Cube extends Solid {
    private static final double SIZE = 0.5;
    public Cube() {
        addPoint(-SIZE, -SIZE, +SIZE);
        addPoint(-SIZE, +SIZE, +SIZE);
        addPoint(+SIZE, +SIZE, +SIZE);
        addPoint(+SIZE, -SIZE, +SIZE);

        addPoint(-SIZE, -SIZE, -SIZE);
        addPoint(-SIZE, +SIZE, -SIZE);
        addPoint(+SIZE, +SIZE, -SIZE);
        addPoint(+SIZE, -SIZE, -SIZE);

        addIndex(0,1);
        addIndex(1,2);
        addIndex(2,3);
        addIndex(3,0);

        addIndex(4,5);
        addIndex(5,6);
        addIndex(6,7);
        addIndex(7,4);

        addIndex(0,4);
        addIndex(1,5);
        addIndex(2,6);
        addIndex(3,7);
    }
}
