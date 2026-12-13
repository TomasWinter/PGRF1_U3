package solid;

import transforms.Cubic;

public abstract class CubicSolid extends Solid {
    public CubicSolid(int n, Cubic cubic) {
        for (int i = 0; i <= n; i++) {
            double t = (double)i/n;
            vb.add(cubic.compute(t));
        }
        for (int i = 0; i < vb.size() - 1; i++) {
            ib.add(i);
            ib.add(i+1);
        }
    }
}
