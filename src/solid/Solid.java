package solid;

import transforms.*;

import java.util.ArrayList;
import java.util.List;

public abstract class Solid {

    public static final int SELECTED_COLOR = 0x00AAFF;

    protected List<Point3D> vb = new ArrayList<>();
    protected List<Integer> ib = new ArrayList<>();

    protected Vec3D position = new Vec3D(0, 0, 0);
    protected Vec3D rotation = new Vec3D(0, 0, 0);
    protected Vec3D scale = new Vec3D(1, 1, 1);

    protected Mat4 modelMatrix = new Mat4Identity();
    protected int color = 0xFFFFFF;
    protected boolean isSelected = false;

    public List<Point3D> getVb() {
        return vb;
    }
    public List<Integer> getIb() {
        return ib;
    }

    protected void applyToModelMatrix() {
        Mat4 modelMatrix = new Mat4Identity();
        modelMatrix = modelMatrix.mul(new Mat4Scale(scale));
        modelMatrix = modelMatrix.mul(new Mat4RotX(rotation.getX()));
        modelMatrix = modelMatrix.mul(new Mat4RotY(rotation.getY()));
        modelMatrix = modelMatrix.mul(new Mat4RotZ(rotation.getZ()));
        modelMatrix = modelMatrix.mul(new Mat4Transl(position));
        this.modelMatrix = modelMatrix;
    }

    protected void addIndex(int i1, int i2) {
        ib.add(i1);
        ib.add(i2);
    }
    protected void addPoint(double x, double y, double z) {
        vb.add(new Point3D(x,y,z));
    }

    public void translate(double x, double y, double z) {
        position = new Vec3D(x + position.getX(),y + position.getY(),z + position.getZ());
        applyToModelMatrix();
    }
    public void rotate(double x, double y, double z) {
        x = Math.toRadians(x);
        y = Math.toRadians(y);
        z = Math.toRadians(z);
        rotation = new Vec3D(x + rotation.getX(), y + rotation.getY(), z + rotation.getZ());
        applyToModelMatrix();
    }
    public void scale(double x, double y, double z) {
        scale = new Vec3D(x + scale.getX(), y + scale.getY(), z + scale.getZ());
        applyToModelMatrix();
    }

    public void setPosition(double x, double y, double z) {
        this.position = new Vec3D(x,y,z);
        applyToModelMatrix();
    }
    public void setRotation(double x, double y, double z) {
        x = Math.toRadians(x);
        y = Math.toRadians(y);
        z = Math.toRadians(z);
        rotation = new Vec3D(x,y,z);
        applyToModelMatrix();
    }
    public void setScale(double x, double y, double z) {
        this.scale = new Vec3D(x,y,z);
        applyToModelMatrix();
    }

    public Vec3D getPosition() {
        return position;
    }
    public Vec3D getRotation() {
        return rotation;
    }
    public Vec3D getScale() {
        return scale;
    }

    public int getColor() {
        return color;
    }
    public void setColor(int color) {
        this.color = color;
    }

    public boolean isSelected() {
        return isSelected;
    }
    public void setSelected(boolean selected) {
        isSelected = selected;
    }

    public Mat4 getModelMatrix() {
        return modelMatrix;
    }
    public void setModelMatrix(Mat4 modelMatrix) {
        this.modelMatrix = modelMatrix;
    }

    // metoda na vytvoření a propejení kruhu
    public void makeCircle(int n, double r, double z)
    {
        int startSize = vb.size(); // počáteční index
        double step = (2*Math.PI) / n; // 360°/počet stran
        for (int i = 0; i < n; i++){
            double angle = i * step;
            double x = r * Math.cos(angle);
            double y = r * Math.sin(angle);
            addPoint(x,y,z);
        }
        // spojení bodů
        for (int i = 0; i < n; i++){
            int nextI = (i + 1) % n;
            addIndex(startSize + i,startSize + nextI);
        }
    }
}
