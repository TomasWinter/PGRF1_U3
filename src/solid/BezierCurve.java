package solid;

import transforms.Cubic;
import transforms.Point3D;

public class BezierCurve extends Solid {

    public BezierCurve() {
        Cubic cubic = new Cubic(Cubic.BEZIER,
                new Point3D(-0.5,-0.5,-0.5),
                new Point3D(0.5,-0.5,-0.5),
                new Point3D(-0.5,0.5,-0.5),
                new Point3D(0.5,0.5,0.5)
        );
        for (int i = 0; i < 100; i++) {
            double t = i/100d;
            vb.add(cubic.compute(t));
        }
        for (int i = 0; i < vb.size() - 1; i++) {
            ib.add(i);
            ib.add(i+1);
        }
    }
}
