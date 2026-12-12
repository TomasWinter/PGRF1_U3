package solid;

import transforms.Point3D;
import transforms.Vec3D;

public class Arrow extends Solid {

    public Arrow()
    {
        vb.add(new Point3D(0.200,0.200,0)); //v0
        vb.add(new Point3D(0.300,0.200,0)); //v1
        vb.add(new Point3D(0.300,0.250,0)); //v2
        vb.add(new Point3D(0.350,0.200,0)); //v3
        vb.add(new Point3D(0.300,0.150,0)); //v4


        ib.add(0);
        ib.add(1);

        ib.add(4);
        ib.add(2);

        ib.add(2);
        ib.add(3);

        ib.add(4);
        ib.add(3);
    }

}
