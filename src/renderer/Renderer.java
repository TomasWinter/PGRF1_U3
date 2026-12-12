package renderer;

import rasterize.LineRasterizer;
import solid.Solid;
import transforms.*;

import java.util.Collection;
import java.util.Random;

public class Renderer {
    private int width;
    private int height;
    private LineRasterizer lineRasterizer;

    private static final Random random = new Random();

    private Mat4 viewMatrix;
    private Mat4 projectionMatrix;

    public Renderer(int width, int height, LineRasterizer lineRasterizer, Mat4 viewMatrix, Mat4 projectionMatrix) {
        this.width = width;
        this.height = height;
        this.lineRasterizer = lineRasterizer;
        this.viewMatrix = viewMatrix;
        this.projectionMatrix = projectionMatrix;
    }

    public static int getRandomColor() {
        return random.nextInt(0x1000000);
    }

    public void render(Solid solid){
        var indexBuffer = solid.getIb();
        var vertexBuffer = solid.getVb();

        Mat4 MvpMatrix = solid.getModelMatrix();
        MvpMatrix = MvpMatrix.mul(viewMatrix);
        MvpMatrix = MvpMatrix.mul(projectionMatrix);

        for (int i = 0; i < indexBuffer.size() - 1; i += 2) {
            int indexA = indexBuffer.get(i);
            int indexB = indexBuffer.get(i + 1);

            Point3D pA = vertexBuffer.get(indexA);
            Point3D pB = vertexBuffer.get(indexB);

            // Model space > world space
            //pA = pA.mul(solid.getModelMatrix());
            //pB = pB.mul(solid.getModelMatrix());

            // World space > view space
            //pA = pA.mul(viewMatrix);
            //pB = pB.mul(viewMatrix);

            //View space > clip space
            //pA = pA.mul(projectionMatrix);
            //pB = pB.mul(projectionMatrix);

            pA = pA.mul(MvpMatrix);
            pB = pB.mul(MvpMatrix);

            //Orezani
            if (isPointOutside(pA) || isPointOutside(pB)) continue;

            //Dehomogenizace
            Vec3D vA = pA.mul(1/ pA.getW()).ignoreW();
            Vec3D vB = pB.mul(1/ pB.getW()).ignoreW();

            vA = transformVector(vA);
            vB = transformVector(vB);

            if (solid.isSelected())
                lineRasterizer.setLineColor(Solid.SELECTED_COLOR);
            else
                lineRasterizer.setLineColor(solid.getColor());
            lineRasterizer.rasterize(
                    (int) Math.round(vA.getX()),
                    (int) Math.round(vA.getY()),
                    (int) Math.round(vB.getX()),
                    (int) Math.round(vB.getY())
            );
        }
    }

    private boolean isPointOutside(Point3D point) {
        double x = point.getX();
        double y = point.getY();
        double z = point.getZ();
        double w = point.getW();
        return !(-w <= x && x <= w
                && -w <= y && y <= w
                && 0 <= z && z <= w);
    }

    private Vec3D transformVector(Vec3D v) {
        return v.mul(new Vec3D(1,-1,1))
                .add(new Vec3D(1,1,0))
                .mul(new Vec3D((width - 1)/2d,(height - 1)/2d,1));
    }

    public void render(Collection<Solid> solids){
        for (Solid solid : solids){
            render(solid);
        }
    }

    public void setViewMatrix(Mat4 viewMatrix) {
        this.viewMatrix = viewMatrix;
    }
    public void setProjectionMatrix(Mat4 projectionMatrix) {
        this.projectionMatrix = projectionMatrix;
    }
}
