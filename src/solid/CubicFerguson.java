package solid;

import transforms.Cubic;
import transforms.Point3D;

public class CubicFerguson extends CubicSolid {
    public CubicFerguson(int n) {
        Cubic cubic = new Cubic(Cubic.FERGUSON,
                new Point3D(-0.5,-0.5,-0.5),
                new Point3D(0.5,0.5,0.5),
                new Point3D(-5,0.5,-0.5),
                new Point3D(-5,0.5,0.5)
        );
        super(n, cubic);
    }
    public CubicFerguson(){
        this(50);
    }
}
