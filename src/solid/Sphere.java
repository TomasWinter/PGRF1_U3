package solid;

public class Sphere extends Solid{
    private static final double SIZE = 0.5;
    public Sphere(int n) {
        // vytvoření kruhů
        for (int i = 1; i < n; i++){
            double z = Math.cos((i*Math.PI)/n) * SIZE;
            double r = Math.sin((i*Math.PI)/n) * SIZE;
            makeCircle(n,r, z);
        }
        // propojení kruhů
        for (int i = 0; i <= n; i++) {
            for (int j = i; j < n*(n-2); j += n)
                addIndex(j,j+n);
        }
        addPoint(0,0,-SIZE); // spodní vrchol
        addPoint(0,0,SIZE); // horní vrchol
        // spojení vrcholů s kruhy
        for (int i = 0; i < n; i++) {
            addIndex(vb.size()-1,i);
            addIndex(vb.size()-2,n*(n-2) + i);
        }
    }
    public Sphere(){
        this(12);
    }
}
