package controller;

import solid.Solid;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TransformController {
    private final Runnable drawScene;
    private final JSpinner xSpinner;
    private final JSpinner ySpinner;
    private final JSpinner zSpinner;
    private final JComboBox<TransformTypes> transformComboBox;

    private boolean muteChangeEvents = false;
    private Solid selectedSolid;

    public TransformController(JSpinner xSpinner, JSpinner ySpinner, JSpinner zSpinner, JComboBox<TransformTypes> transformComboBox, Runnable drawScene) {
        this.drawScene = drawScene;
        this.xSpinner = xSpinner;
        this.ySpinner = ySpinner;
        this.zSpinner = zSpinner;
        this.transformComboBox = transformComboBox;

        xSpinner.setEnabled(false);
        ySpinner.setEnabled(false);
        zSpinner.setEnabled(false);
        transformComboBox.setEnabled(false);

        xSpinner.addChangeListener(this::onValueChange);
        ySpinner.addChangeListener(this::onValueChange);
        zSpinner.addChangeListener(this::onValueChange);
        transformComboBox.addActionListener(e -> changeInputValues());
    }

    private void onValueChange(ChangeEvent changeEvent) {
        if (selectedSolid == null) return;
        if (muteChangeEvents) return;

        if (transformComboBox.getSelectedItem() == TransformTypes.TRANSLATE) {
            selectedSolid.setPosition(
                    (Double)xSpinner.getValue(),
                    (Double)ySpinner.getValue(),
                    (Double)zSpinner.getValue());
        }
        else if (transformComboBox.getSelectedItem() == TransformTypes.ROTATE){
            selectedSolid.setRotation(
                    (Double)xSpinner.getValue(),
                    (Double)ySpinner.getValue(),
                    (Double)zSpinner.getValue());
        }
        else if (transformComboBox.getSelectedItem() == TransformTypes.SCALE) {
            selectedSolid.setScale(
                    (Double)xSpinner.getValue(),
                    (Double)ySpinner.getValue(),
                    (Double)zSpinner.getValue());
        }
        drawScene.run();
    }

    private void changeInputValues() {
        if (selectedSolid == null) return;
        muteChangeEvents = true;
        if (transformComboBox.getSelectedItem() == TransformTypes.TRANSLATE) {
            xSpinner.setValue(selectedSolid.getPosition().getX());
            ySpinner.setValue(selectedSolid.getPosition().getY());
            zSpinner.setValue(selectedSolid.getPosition().getZ());
            setStepSize(xSpinner, 0.1);
            setStepSize(ySpinner, 0.1);
            setStepSize(zSpinner, 0.1);
        }
        else if (transformComboBox.getSelectedItem() == TransformTypes.ROTATE) {
            xSpinner.setValue(selectedSolid.getRotation().getX());
            ySpinner.setValue(selectedSolid.getRotation().getY());
            zSpinner.setValue(selectedSolid.getRotation().getZ());
            setStepSize(xSpinner, 10);
            setStepSize(ySpinner, 10);
            setStepSize(zSpinner, 10);
        }
        else if (transformComboBox.getSelectedItem() == TransformTypes.SCALE) {
            xSpinner.setValue(selectedSolid.getScale().getX());
            ySpinner.setValue(selectedSolid.getScale().getY());
            zSpinner.setValue(selectedSolid.getScale().getZ());
            setStepSize(xSpinner, 0.1);
            setStepSize(ySpinner, 0.1);
            setStepSize(zSpinner, 0.1);
        }
        muteChangeEvents = false;
    }

    private void setStepSize(JSpinner spinner, double stepSize){
        SpinnerModel model = spinner.getModel();
        if (model instanceof SpinnerNumberModel numberModel) {
            numberModel.setStepSize(stepSize);
        }
    }

    public void setSelectedSolid(Solid selectedSolid) {
        if (this.selectedSolid != null)
            this.selectedSolid.setSelected(false);
        this.selectedSolid = selectedSolid;
        changeInputValues();
        xSpinner.setEnabled(true);
        ySpinner.setEnabled(true);
        zSpinner.setEnabled(true);
        transformComboBox.setEnabled(true);
        selectedSolid.setSelected(true);
    }
}
