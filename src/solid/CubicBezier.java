package solid;

import transforms.Cubic;
import transforms.Point3D;

public class CubicBezier extends CubicSolid {

    public CubicBezier(int n) {
        Cubic cubic = new Cubic(Cubic.BEZIER,
                new Point3D(-0.5,-0.5,-0.5),
                new Point3D(0.5,-0.5,-0.5),
                new Point3D(-0.5,0.5,-0.5),
                new Point3D(0.5,0.5,0.5)
        );
        super(n, cubic);
    }
    public CubicBezier() {
        this(50);
    }
}
