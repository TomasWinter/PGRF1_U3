package view;

import controller.CreateableSolids;
import controller.TransformTypes;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Collections;

public class Window extends JFrame {

    private final Panel paintPanel;

    private final JPanel toolPanel;

    private final JPanel transformPanel;
    private final JSpinner xSpinner;
    private final JSpinner ySpinner;
    private final JSpinner zSpinner;
    private final JComboBox<TransformTypes> transformComboBox;

    private final JPanel createPanel;
    private final JComboBox<CreateableSolids> shapeComboBox;
    private final JButton createButton;
    private final JButton deleteButton;
    private final JButton clearButton;
    private final JButton resetButton;

    private static final int LINE_HEIGHT = 30;
    private static final int EAST_WIDTH = 200;

    public Window(int width, int height) {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("PGRF1");

        // Raster
        paintPanel = new Panel(width, height);
        paintPanel.setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, Collections.emptySet());
        paintPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                paintPanel.grabFocus();
            }
        });
        add(paintPanel, BorderLayout.CENTER);

        // Nastroje
        toolPanel = new JPanel();
        toolPanel.setLayout(new BoxLayout(toolPanel, BoxLayout.Y_AXIS));
        add(toolPanel, BorderLayout.EAST);

        // Transforms
        transformPanel = new JPanel();
        transformPanel.setLayout(new BoxLayout(transformPanel, BoxLayout.Y_AXIS));
        transformPanel.setBorder(new TitledBorder("Transform"));
        transformPanel.setMaximumSize(new Dimension(EAST_WIDTH,LINE_HEIGHT*4));
        toolPanel.add(transformPanel);

        //--transformComboBox
        transformComboBox = new JComboBox<>(TransformTypes.values());
        transformPanel.add(transformComboBox);
        //--tranformSpinners
        xSpinner = createSpinner('X');
        ySpinner = createSpinner('Y');
        zSpinner = createSpinner('Z');

        // Create
        createPanel = new JPanel();
        createPanel.setLayout(new BoxLayout(createPanel, BoxLayout.Y_AXIS));
        createPanel.setBorder(new TitledBorder("Create"));
        createPanel.setMaximumSize(new Dimension(EAST_WIDTH,(int)(LINE_HEIGHT*5)));
        toolPanel.add(createPanel);

        shapeComboBox = new JComboBox<>(CreateableSolids.values());
        createPanel.add(shapeComboBox);

        createButton = createButton("ADD", createPanel);
        deleteButton = createButton("DELETE", createPanel);
        clearButton = createButton("CLEAR SCENE", createPanel);
        resetButton = createButton("RESET SCENE", createPanel);

        pack();
        setVisible(true);
        paintPanel.setFocusable(true);
        paintPanel.grabFocus();
    }

    private JButton createButton(String text, JPanel parent) {
        JPanel wrapper = new JPanel(new BorderLayout());
        JButton button = new JButton(text);
        wrapper.add(button, BorderLayout.CENTER);
        parent.add(wrapper);
        return button;
    }

    private JSpinner createSpinner(char axis){
        JSpinner spinner = new JSpinner(getDoubleSpinnerModel());
        spinner.setPreferredSize(new Dimension(100,LINE_HEIGHT));

        JPanel tempPanelVar = new JPanel(new BorderLayout());
        tempPanelVar.add(new JLabel(" "+axis+":"),BorderLayout.WEST);
        tempPanelVar.add(spinner,BorderLayout.EAST);
        transformPanel.add(tempPanelVar);
        return spinner;
    }

    private SpinnerModel getDoubleSpinnerModel() {
        return new SpinnerNumberModel(0d, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, 0.1);
    }

    public Panel getPaintPanel() {
        return paintPanel;
    }
    public JComboBox<TransformTypes> getTransformComboBox() {
        return transformComboBox;
    }
    public JSpinner getzSpinner() {
        return zSpinner;
    }
    public JSpinner getySpinner() {
        return ySpinner;
    }
    public JSpinner getxSpinner() {
        return xSpinner;
    }

    public JComboBox<CreateableSolids> getShapeComboBox() {
        return shapeComboBox;
    }
    public JButton getCreateButton() {
        return createButton;
    }
    public JButton getDeleteButton() {
        return deleteButton;
    }
    public JButton getClearButton() {
        return clearButton;
    }
    public JButton getResetButton() {
        return resetButton;
    }
}
