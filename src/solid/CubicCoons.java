package solid;

import transforms.Cubic;
import transforms.Point3D;

public class CubicCoons extends CubicSolid {

    public CubicCoons(int n) {
        Cubic cubic = new Cubic(Cubic.COONS,
                new Point3D(-0.5, -0.5, -0.5),
                new Point3D( 1, 0, 1),
                new Point3D(-1, 0, -1),
                new Point3D( 0.5, 0.5, 0.5)
        );
        super(n, cubic);
    }
    public CubicCoons() {
        this(50);
    }
}
