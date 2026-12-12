package solid;

public class Pyramid extends Solid {
    private static final double SIZE = 0.5;
    public Pyramid() {
        addPoint(-SIZE, -SIZE, -SIZE);
        addPoint(-SIZE, +SIZE, -SIZE);
        addPoint(+SIZE, +SIZE, -SIZE);
        addPoint(+SIZE, -SIZE, -SIZE);

        addPoint(0, 0, +SIZE);

        addIndex(0,1);
        addIndex(1,2);
        addIndex(2,3);
        addIndex(3,0);

        addIndex(0,4);
        addIndex(1,4);
        addIndex(2,4);
        addIndex(3,4);
    }
}
