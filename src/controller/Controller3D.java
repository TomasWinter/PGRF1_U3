package controller;

import rasterize.LineRasterizer;
import rasterize.LineRasterizerTrivial;
import renderer.Renderer;
import solid.*;
import transforms.*;
import view.Panel;
import view.Window;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class Controller3D {
    private final Panel panel;

    //Rasterizers
    private final LineRasterizer lineRasterizer;

    //Renderers
    private final Renderer renderer;

    //Solid Snakes
    private final List<Solid> solids = new ArrayList<Solid>();
    private final List<Solid> lockedSolids = new ArrayList<Solid>();
    private Solid lastSolid = null;

    private int selectedIndex = -1;
    private Solid selectedSolid;

    private final AxisX axisX = new AxisX();
    private final AxisY axisY = new AxisY();
    private final AxisZ axisZ = new AxisZ();

    private Camera camera;
    private Mat4 projectionMatrix;

    private final Mat4PerspRH perspectiveMatrix;
    private final Mat4OrthoRH orthogonalMatrix;

    private static final double CAM_SPEED = 0.1;
    private static final double CAM_PITCH = Math.toRadians(10);

    public Controller3D(Window window) {
        this.panel = window.getPanel();

        addLockedSolid(axisX);
        addLockedSolid(axisY);
        addLockedSolid(axisZ);

        this.camera = new Camera()
                .withPosition(new Vec3D(0, -1.5, 1))
                .withAzimuth(Math.toRadians(90))
                .withZenith(Math.toRadians(-20))
                .withFirstPerson(true);

        perspectiveMatrix = new Mat4PerspRH(
                Math.toRadians(90),
                panel.getRaster().getHeight() / (double) panel.getRaster().getWidth(),
                0.1,
                100
        );
        orthogonalMatrix = new Mat4OrthoRH(
                10,
                10,
                0.1,
                100
        );

        projectionMatrix = perspectiveMatrix;

        this.lineRasterizer = new LineRasterizerTrivial(panel.getRaster());
        this.renderer = new Renderer(
                panel.getRaster().getWidth(),
                panel.getRaster().getHeight(),
                lineRasterizer,
                camera.getViewMatrix(),
                projectionMatrix
        );

        addSolid(new Cube());
        lastSolid.setPosition(2.5,0.5,0.5);
        addSolid(new Cylinder());
        lastSolid.setPosition(1.5,0.5,0.5);
        addSolid(new Sphere());
        lastSolid.setPosition(-0.5,0.5,0.5);
        addSolid(new BezierCurve());
        lastSolid.setPosition(0.5,0.5,0.5);

        addSolid(new SolidText("abcdefghijklm\nnopqrstuvwxyz\n1234567890\n! ?"));
        lastSolid.setColor(0x00FF00);
        lastSolid.setPosition(0,0,3);

        initListeners();

        drawScene();
    }

    private void initListeners() {
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

            }
        });
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                double rotate = 0;
                if (e.getKeyCode() == KeyEvent.VK_W) {
                    camera = camera.forward(CAM_SPEED);
                } else if (e.getKeyCode() == KeyEvent.VK_S) {
                    camera = camera.backward(CAM_SPEED);
                }  else if (e.getKeyCode() == KeyEvent.VK_A) {
                    camera = camera.left(CAM_SPEED);
                } else if (e.getKeyCode() == KeyEvent.VK_D) {
                    camera = camera.right(CAM_SPEED);
                } else if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
                    camera = camera.up(CAM_SPEED);
                } else if (e.getKeyCode() == KeyEvent.VK_CONTROL) {
                    camera = camera.down(CAM_SPEED);
                } else if (e.getKeyCode() == KeyEvent.VK_Q  || e.getKeyCode() == KeyEvent.VK_LEFT) {
                    camera = camera.withAzimuth(camera.getAzimuth() + CAM_PITCH);
                }  else if (e.getKeyCode() == KeyEvent.VK_E || e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    camera = camera.withAzimuth(camera.getAzimuth() - CAM_PITCH);
                }  else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                    camera = camera.withZenith(camera.getZenith() - CAM_PITCH);
                }  else if (e.getKeyCode() == KeyEvent.VK_UP) {
                    camera = camera.withZenith(camera.getZenith() + CAM_PITCH);
                }  else if (e.getKeyCode() == KeyEvent.VK_P) {
                    if (projectionMatrix == orthogonalMatrix)
                        projectionMatrix = perspectiveMatrix;
                    else
                        projectionMatrix = orthogonalMatrix;
                    renderer.setProjectionMatrix(projectionMatrix);
                } else if (e.getKeyCode() == KeyEvent.VK_TAB) {
                    if (selectedSolid != null)
                        selectedSolid.setSelected(false);
                    selectedIndex = (selectedIndex + 1) % solids.size();
                    selectedSolid = solids.get(selectedIndex);
                    selectedSolid.setSelected(true);
                } else if (e.getKeyCode() == KeyEvent.VK_R) {
                    if (selectedSolid != null) {
                        //selectedSolid.rotate(new Vec3D(0,0,Math.toRadians(10)));
                        //selectedSolid.translate(new Vec3D(0,0,0.1));
                        selectedSolid.scale(0.5,0,0);
                    }
                }
                renderer.setViewMatrix(camera.getViewMatrix());
                drawScene();
            }
        });
    }

    private void addSolid(Solid solid){
        solids.add(solid);
        lastSolid = solid;
    }
    private void addLockedSolid(Solid solid){
        lockedSolids.add(solid);
        lastSolid = solid;
    }

    private void drawScene()
    {
        panel.getRaster().clear();

        renderer.render(lockedSolids);
        renderer.render(solids);

        panel.repaint();
    }
}
