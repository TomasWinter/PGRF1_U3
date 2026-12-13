package controller;

import rasterize.LineRasterizer;
import rasterize.LineRasterizerTrivial;
import renderer.Renderer;
import solid.*;
import transforms.*;
import view.Panel;
import view.Window;

import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class Controller3D {
    private final Panel panel;
    private final Window window;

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
    private final TransformController transformController;

    private final AxisX axisX = new AxisX();
    private final AxisY axisY = new AxisY();
    private final AxisZ axisZ = new AxisZ();

    private int lastMouseX = 0;
    private int lastMouseY = 0;
    private Camera camera;
    private Mat4 projectionMatrix;

    private final Mat4PerspRH perspectiveMatrix;
    private final Mat4OrthoRH orthogonalMatrix;

    private static final double CAM_ROT_SPEED = 0.005;
    private static final double CAM_MOVE_SPEED = 0.2;

    public Controller3D(Window window) {
        this.window = window;
        this.panel = window.getPaintPanel();

        // Transform Controller
        transformController = new TransformController(
                window,
                this::drawScene
        );

        // Osy
        addLockedSolid(axisX);
        addLockedSolid(axisY);
        addLockedSolid(axisZ);

        // Kamera
        this.camera = new Camera()
                .withPosition(new Vec3D(0.5, -2, 1.8))
                .withAzimuth(Math.toRadians(90))
                .withZenith(Math.toRadians(0))
                .withFirstPerson(true);
        // Perspektivni
        perspectiveMatrix = new Mat4PerspRH(
                Math.toRadians(90),
                panel.getRaster().getHeight() / (double) panel.getRaster().getWidth(),
                0.1,
                100
        );
        // Orthogonalni
        orthogonalMatrix = new Mat4OrthoRH(
                panel.getRaster().getWidth() / 100d,
                panel.getRaster().getHeight() / 100d,
                0.1,
                100
        );
        projectionMatrix = perspectiveMatrix;

        // Renderer
        this.lineRasterizer = new LineRasterizerTrivial(panel.getRaster());
        this.renderer = new Renderer(
                panel.getRaster().getWidth(),
                panel.getRaster().getHeight(),
                lineRasterizer,
                camera.getViewMatrix(),
                projectionMatrix
        );

        initSolids();
        initListeners();

        drawScene();
    }

    // vytvoření základní scény
    private void initSolids() {
        // Ovladani
        addLockedSolid(new SolidText("OVLADANI"));
        lastSolid.setPosition(-1,6,3.6);
        lastSolid.setColor(0xAAAAAA);
        addLockedSolid(new SolidText("pohyb\n\nkamera\nPERSPEKTIVA\nvyber"));
        lastSolid.setPosition(-1,6,3);
        addLockedSolid(new SolidText("wsad\nSHIFT CTRL\nmys\nP\ntab"));
        lastSolid.setColor(0x00FFA0);
        lastSolid.setPosition(2,6,3);

        // Transformovani
        addLockedSolid(new SolidText("VYBER"));
        lastSolid.setPosition(-1,6,6.8);
        lastSolid.setColor(0xAAAAAA);
        addLockedSolid(new SolidText("Vybrany solid je zvyreznen modre"));
        lastSolid.setPosition(-1,6,6.2);

        // Vytvereni
        addLockedSolid(new SolidText("Vytvareni"));
        lastSolid.setPosition(-1,6,5.6);
        lastSolid.setColor(0xAAAAAA);
        addLockedSolid(new SolidText("Po vytvoreni se tvar objevi\nna souradnicich 0 0 0"));
        lastSolid.setPosition(-1,6,5);

        // Skupina 1
        addSolid(new SolidText("skupina 1\n\nkrychle\npyramida"));
        lastSolid.setPosition(5.5,3,3);
        lastSolid.setRotation(0,0,-90);
        addSolid(new Cube());
        lastSolid.setPosition(5.5,3,0.5);
        addSolid(new Pyramid());
        lastSolid.setPosition(5.5,2,0.5);

        // Skupina 2
        addSolid(new SolidText("skupina 2\n\nvalec\nkuzel"));
        lastSolid.setPosition(5.5,0,3);
        lastSolid.setRotation(0,0,-90);
        addSolid(new Cylinder());
        lastSolid.setPosition(5.5,0,0.5);
        addSolid(new Spike());
        lastSolid.setPosition(5.5,-1,0.5);

        // Skupina 3
        addSolid(new SolidText("skupina 3\n\nkoule"));
        lastSolid.setPosition(5.5,-3,3);
        lastSolid.setRotation(0,0,-90);
        addSolid(new Sphere());
        lastSolid.setPosition(5.5,-3,0.5);

        // Krivky
        addLockedSolid(new SolidText("krivky"));
        lastSolid.setPosition(-5.5,0,3);
        lastSolid.setRotation(0,0,90);
        lastSolid.setColor(0xAAAAAA);

        // Bezier
        addSolid(new SolidText("bezier"));
        lastSolid.setPosition(-5.5,-1.2,1.5);
        lastSolid.setRotation(0,0,90);
        addLockedSolid(new Cube());
        lastSolid.setPosition(-5.5,-0.5,0.5);
        lastSolid.setColor(0x505050);
        addSolid(new CubicBezier());
        lastSolid.setPosition(-5.5,-0.5,0.5);

        addSolid(new SolidText("ferguson"));
        lastSolid.setPosition(-5.5,-3.4,2);
        lastSolid.setRotation(0,0,90);
        addLockedSolid(new Cube());
        lastSolid.setPosition(-5.5,-2.5,0.5);
        lastSolid.setColor(0x505050);
        addSolid(new CubicFerguson());
        lastSolid.setPosition(-5.5,-2.5,0.5);

        addSolid(new SolidText("coons"));
        lastSolid.setPosition(-5.5,-5,1.5);
        lastSolid.setRotation(0,0,90);
        addLockedSolid(new Cube());
        lastSolid.setPosition(-5.5,-4.5,0.5);
        lastSolid.setColor(0x505050);
        addSolid(new CubicCoons());
        lastSolid.setPosition(-5.5,-4.5,0.5);

        // Param
        addSolid(new SolidText("paramatricke\nkrivky"));
        lastSolid.setPosition(-5.5,1.5,2);
        lastSolid.setRotation(0,0,90);

        addLockedSolid(new Cube());
        lastSolid.setPosition(-5.5,3.5,0.5);
        lastSolid.setColor(0x505050);
        addLockedSolid(new Cube());
        lastSolid.setPosition(-5.5,2,0.5);
        lastSolid.setColor(0x505050);

        addSolid(new ParamCurve((t) -> { // parabola
            return new Point3D(t,t,Math.pow((t-0.5)*2,2));
        }));
        lastSolid.setPosition(-5.5,2,0.5);
        addSolid(new ParamCurve(100,(t -> { // elastický easeIn
            double x = -Math.pow(2,10*t-10) * Math.sin((t*10-10.75) * ((2 * Math.PI) / 3));
            return new Point3D(t,t,x);
        })));
        lastSolid.setPosition(-5.5,3.5,0.5);
    }

    // inicializace eventů
    private void initListeners() {
        window.getCreateButton().addActionListener(this::addButtonPressed);
        window.getDeleteButton().addActionListener(this::removeButtonPressed);
        window.getClearButton().addActionListener(this::clearButtonPressed);
        window.getResetButton().addActionListener(this::resetSceneButtonPressed);

        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) { // Zacatek pohybu kamery
                lastMouseX = e.getXOnScreen();
                lastMouseY = e.getYOnScreen();
            }
        });

        panel.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) { // Pohyb kamera
                int xDelta = e.getXOnScreen() - lastMouseX;
                int yDelta = e.getYOnScreen() - lastMouseY;
                camera = camera.addAzimuth(-xDelta * CAM_ROT_SPEED);
                camera = camera.addZenith(-yDelta * CAM_ROT_SPEED);
                renderer.setViewMatrix(camera.getViewMatrix());
                drawScene();
                lastMouseX = e.getXOnScreen();
                lastMouseY = e.getYOnScreen();
            }
        });

        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) { // Ovladani klaves
                double rotate = 0;
                if (e.getKeyCode() == KeyEvent.VK_W) {  //W - dopredu
                    camera = camera.forward(CAM_MOVE_SPEED);
                } else if (e.getKeyCode() == KeyEvent.VK_S) { //S - dozadu
                    camera = camera.backward(CAM_MOVE_SPEED);
                }  else if (e.getKeyCode() == KeyEvent.VK_A) { //A - doleva
                    camera = camera.left(CAM_MOVE_SPEED);
                } else if (e.getKeyCode() == KeyEvent.VK_D) { //D - doprava
                    camera = camera.right(CAM_MOVE_SPEED);
                } else if (e.getKeyCode() == KeyEvent.VK_SHIFT) { //SHIFT - nahoru
                    camera = camera.up(CAM_MOVE_SPEED);
                } else if (e.getKeyCode() == KeyEvent.VK_CONTROL) { //CTRL - dolu
                    camera = camera.down(CAM_MOVE_SPEED);
                } else if (e.getKeyCode() == KeyEvent.VK_P) { // P - zmena perspektivy
                    if (projectionMatrix == orthogonalMatrix)
                        projectionMatrix = perspectiveMatrix;
                    else
                        projectionMatrix = orthogonalMatrix;
                    renderer.setProjectionMatrix(projectionMatrix);
                } else if (e.getKeyCode() == KeyEvent.VK_TAB) { // TAB - zmena vybraneho objektu
                    changeSelection(selectedIndex + 1);
                }
                renderer.setViewMatrix(camera.getViewMatrix());
                drawScene();
            }
        });
    }

    // přidání solidu
    private void addSolid(Solid solid){
        solids.add(solid);
        lastSolid = solid;
    }
    // přidání solidu, který nejde vybrat
    private void addLockedSolid(Solid solid){
        lockedSolids.add(solid);
        lastSolid = solid;
    }

    // změna selekce solidu
    private void changeSelection(int i){
        if (solids.isEmpty()) {
            selectedIndex = -1;
            selectedSolid = null;
        } else {
            // outOfBounds vyřešeno modulem
            selectedIndex = i % solids.size();
            selectedSolid = solids.get(selectedIndex);
        }
        transformController.setSelectedSolid(selectedSolid);
    }

    // UI button event listenery
    // přidat objekt
    private void addButtonPressed(ActionEvent e){
        // vytvoření správného solidu pomocí switch case
        Solid createdSolid = switch (window.getShapeComboBox().getSelectedItem()) {
            case CreateableSolids.CYLINDER -> new Cylinder();
            case CreateableSolids.PYRAMID -> new Pyramid();
            case CreateableSolids.SPHERE -> new Sphere();
            case CreateableSolids.SPIKE -> new Spike();
            case CreateableSolids.BEZIER -> new CubicBezier();
            case CreateableSolids.COONS -> new CubicCoons();
            case CreateableSolids.FERGUSON -> new CubicFerguson();
            case CreateableSolids.PARABOLA -> new ParamCurve((t) -> { // parabola
                return new Point3D(t,t,Math.pow((t-0.5)*2,2));
            });
            case CreateableSolids.ELASTIC_EASE -> new ParamCurve(100,(t -> { // elastický easeIn
                double x = -Math.pow(2,10*t-10) * Math.sin((t*10-10.75) * ((2 * Math.PI) / 3));
                return new Point3D(t,t,x);
            }));
            case null, default -> new Cube();
        };
        addSolid(createdSolid);
        // změnu selekce na vytvořený solid
        changeSelection(solids.size()-1);
        drawScene();
    }
    // odebrat objekt
    private void removeButtonPressed(ActionEvent e){
        if (selectedIndex < 0) return;
        if (selectedIndex >= solids.size()) return;
        solids.remove(selectedIndex);
        changeSelection(selectedIndex);
        drawScene();
    }
    // vyčistit scénu
    private void clearButtonPressed(ActionEvent e){
        solids.clear();
        lockedSolids.clear();
        lockedSolids.add(axisX);
        lockedSolids.add(axisY);
        lockedSolids.add(axisZ);
        changeSelection(-1);
        drawScene();
    }
    // Resetovat scenu
    private void resetSceneButtonPressed(ActionEvent e) {
        clearButtonPressed(e);
        initSolids();
        drawScene();
    }
    // vykresleni sceny
    private void drawScene()
    {
        panel.getRaster().clear();

        renderer.render(lockedSolids);
        renderer.render(solids);

        panel.repaint();
    }
}
