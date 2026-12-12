package view;

import controller.TransformTypes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Collections;

public class Window extends JFrame {

    private final Panel paintPanel;
    private final JPanel toolPanel;

    private final JSpinner xSpinner;
    private final JSpinner ySpinner;
    private final JSpinner zSpinner;
    private final JComboBox<TransformTypes> transformComboBox;

    private final JSlider timeSlider;

    public Window(int width, int height) {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("PGRF1 2025/2026");
        setVisible(true);

        xSpinner = new JSpinner(getDoubleSpinnerModel());
        ySpinner = new JSpinner(getDoubleSpinnerModel());
        zSpinner = new JSpinner(getDoubleSpinnerModel());
        transformComboBox = new JComboBox<TransformTypes>(TransformTypes.values());

        timeSlider = new JSlider();

        paintPanel = new Panel(width, height);
        paintPanel.setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, Collections.EMPTY_SET);
        paintPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                paintPanel.grabFocus();
            }
        });

        toolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        add(paintPanel, BorderLayout.CENTER);
        add(toolPanel, BorderLayout.NORTH);
        add(timeSlider, BorderLayout.SOUTH);

        toolPanel.add(transformComboBox);
        toolPanel.add(new JLabel("X:"));
        toolPanel.add(xSpinner);
        toolPanel.add(new JLabel("Y:"));
        toolPanel.add(ySpinner);
        toolPanel.add(new JLabel("Z:"));
        toolPanel.add(zSpinner);

        pack();
        paintPanel.setFocusable(true);
        paintPanel.grabFocus();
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
}
