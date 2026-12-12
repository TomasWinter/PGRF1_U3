package solid;

import transforms.Point3D;

public class AxisZ extends Solid{
    public AxisZ() {
        vb.add(new Point3D(0,0,0));
        vb.add(new Point3D(0,0,1));

        this.color = 0x0000FF;

        ib.add(0);
        ib.add(1);
    }
}
