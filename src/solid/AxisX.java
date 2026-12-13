package solid;

import transforms.Mat4;
import transforms.Mat4Identity;
import transforms.Point3D;

public class AxisX extends Solid {
    public AxisX() {
        vb.add(new Point3D(0,0,0));
        vb.add(new Point3D(1,0,0));

        this.color = 0xFF0000;

        ib.add(0);
        ib.add(1);
    }

    // vypnutí modelovací transformace
    @Override
    public Mat4 getModelMatrix() {
        return new Mat4Identity();
    }
}
