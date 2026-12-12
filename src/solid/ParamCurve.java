package solid;

import transforms.Point3D;

public class ParamCurve extends Solid {

    public interface ICurveParam {
        public static final ICurveParam DEFAULT = (t -> {
            int periods = 4;
            double amplitude = 0.5;
            double z = amplitude * Math.sin(2 * Math.PI * periods * t);
            return new Point3D(t,t,z);
        });
        public Point3D getPoint(double t);
    }

    public ParamCurve(int n, ICurveParam func) {
        Point3D offset = new Point3D(-0.5,-0.5,-0.5,0);
        for (int i = 0; i <= n; i++) {
            double t = i/ (double)n;
            vb.add(func.getPoint(t).add(offset));
        }
        for (int i = 0; i < vb.size() - 1; i++) {
            ib.add(i);
            ib.add(i+1);
        }
    }
    public ParamCurve(int n){
        this(n, ICurveParam.DEFAULT);
    }
    public ParamCurve(ICurveParam func){
        this(20, func);
    }
    public ParamCurve(){
        this(50, ICurveParam.DEFAULT);
    }
}
