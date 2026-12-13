package controller;

import solid.*;
import view.Window;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import java.awt.event.ActionEvent;
import java.util.function.Consumer;

// třída na ovládání transformací(translate, rotate, scale) objektů pomocí UI
public class TransformController {
    private final Runnable drawScene;

    private final JSpinner xSpinner;
    private final JSpinner ySpinner;
    private final JSpinner zSpinner;
    private final JComboBox<TransformTypes> transformComboBox;

    private boolean muteChangeEvents = false;
    private Solid selectedSolid;

    public TransformController(Window window, Runnable drawScene) {
        this.drawScene = drawScene;

        this.xSpinner = window.getxSpinner();
        this.ySpinner = window.getySpinner();
        this.zSpinner = window.getzSpinner();
        this.transformComboBox = window.getTransformComboBox();

        //vypnutí elementů (není vybraný solid)
        xSpinner.setEnabled(false);
        ySpinner.setEnabled(false);
        zSpinner.setEnabled(false);
        transformComboBox.setEnabled(false);

        // listenery
        xSpinner.addChangeListener(this::onValueChange);
        ySpinner.addChangeListener(this::onValueChange);
        zSpinner.addChangeListener(this::onValueChange);
        transformComboBox.addActionListener(e -> changeInputValues());
    }

    // když uživatel zadá změní pozici/rotaci/scale
    private void onValueChange(ChangeEvent changeEvent) {
        if (selectedSolid == null) return;
        if (muteChangeEvents) return; // ignorování změn neprovedené uživatelem

        if (transformComboBox.getSelectedItem() == TransformTypes.POSITION) { // translace
            selectedSolid.setPosition(
                    (Double)xSpinner.getValue(),
                    (Double)ySpinner.getValue(),
                    (Double)zSpinner.getValue());
        }
        else if (transformComboBox.getSelectedItem() == TransformTypes.ROTATION){ // rotace
            selectedSolid.setRotation(
                    (Double)xSpinner.getValue(),
                    (Double)ySpinner.getValue(),
                    (Double)zSpinner.getValue());
        }
        else if (transformComboBox.getSelectedItem() == TransformTypes.SCALE) { // škálování
            selectedSolid.setScale(
                    (Double)xSpinner.getValue(),
                    (Double)ySpinner.getValue(),
                    (Double)zSpinner.getValue());
        }
        drawScene.run();
    }

    // metoda na zobrazení parametrů transformace uživateli při výběru nového solidu
    private void changeInputValues() {
        if (selectedSolid == null) return;

        muteChangeEvents = true; // vypnutí eventu, aby ho změny hodnot nemohli vyvolat
        if (transformComboBox.getSelectedItem() == TransformTypes.POSITION) { // vypsání pozice
            xSpinner.setValue(selectedSolid.getPosition().getX());
            ySpinner.setValue(selectedSolid.getPosition().getY());
            zSpinner.setValue(selectedSolid.getPosition().getZ());
            setStepSize(xSpinner, 0.1);
            setStepSize(ySpinner, 0.1);
            setStepSize(zSpinner, 0.1);
        }
        else if (transformComboBox.getSelectedItem() == TransformTypes.ROTATION) { // vypsání rotace
            xSpinner.setValue(Math.toDegrees(selectedSolid.getRotation().getX()));
            ySpinner.setValue(Math.toDegrees(selectedSolid.getRotation().getY()));
            zSpinner.setValue(Math.toDegrees(selectedSolid.getRotation().getZ()));
            setStepSize(xSpinner, 10);
            setStepSize(ySpinner, 10);
            setStepSize(zSpinner, 10);
        }
        else if (transformComboBox.getSelectedItem() == TransformTypes.SCALE) { // vypsání velikosti
            xSpinner.setValue(selectedSolid.getScale().getX());
            ySpinner.setValue(selectedSolid.getScale().getY());
            zSpinner.setValue(selectedSolid.getScale().getZ());
            setStepSize(xSpinner, 0.1);
            setStepSize(ySpinner, 0.1);
            setStepSize(zSpinner, 0.1);
        }
        muteChangeEvents = false;
    }

    // změna stepSize pro JSpinner transformace, rotace má step size 10, ostatní 0.1
    private void setStepSize(JSpinner spinner, double stepSize){
        SpinnerModel model = spinner.getModel();
        if (model instanceof SpinnerNumberModel numberModel) {
            numberModel.setStepSize(stepSize);
        }
    }

    // změna UI a zvýraznění při výběru solidu
    public void setSelectedSolid(Solid selectedSolid) {
        if (this.selectedSolid != null)
            this.selectedSolid.setSelected(false); // vypnutí zvýraznění
        this.selectedSolid = selectedSolid;

        changeInputValues(); // vypsaní nových hodnot do UI
        if (selectedSolid == null){ // deaktivace UI když neni vybraný solid
            xSpinner.setEnabled(false);
            ySpinner.setEnabled(false);
            zSpinner.setEnabled(false);
            transformComboBox.setEnabled(false);
        }
        else { // aktivace UI když solid je vybraný
            xSpinner.setEnabled(true);
            ySpinner.setEnabled(true);
            zSpinner.setEnabled(true);
            transformComboBox.setEnabled(true);
            selectedSolid.setSelected(true);
        }
    }
}
