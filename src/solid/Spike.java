package solid;

public class Spike extends Solid{
    public Spike(int n) {
        makeCircle(n,0.5,-0.5);
        addPoint(0,0,0.5);
        for (int i = 0; i < n; i++){
            addIndex(i,n);
        }
    }

    public Spike() {
        this(12);
    }
}
