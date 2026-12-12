package solid;

public class Cylinder extends Solid {
    public Cylinder(int n) {
        makeCircle(n,0.5,-0.5);
        makeCircle(n,0.5,0.5);
        for (int i = 0; i < n; i++){
            addIndex(i,i+n);
        }
    }
    public Cylinder() {
        this(12);
    }
}
