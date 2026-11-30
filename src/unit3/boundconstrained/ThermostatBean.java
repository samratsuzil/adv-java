package unit3.boundconstrained;

import java.beans.*;
import java.io.Serializable;

public class ThermostatBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private int targetTemperature; // Bound + Constrained property (in Celsius)
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private final VetoableChangeSupport vcs = new VetoableChangeSupport(this);

    public ThermostatBean() {
        this.targetTemperature = 22;
    }

    public int getTargetTemperature() {
        return targetTemperature;
    }

    public void setTargetTemperature(int newTemp) throws PropertyVetoException {
        int oldTemp = this.targetTemperature;
        if (oldTemp == newTemp) {
            return;
        }

        // 1. Validate / allow veto before mutating state
        vcs.fireVetoableChange("targetTemperature", oldTemp, newTemp);

        // 2. Commit new value
        this.targetTemperature = newTemp;

        // 3. Notify bound listeners after change
        pcs.firePropertyChange("targetTemperature", oldTemp, newTemp);
    }

    public void addPropertyChangeListener(PropertyChangeListener l) {
        pcs.addPropertyChangeListener(l);
    }

    public void removePropertyChangeListener(PropertyChangeListener l) {
        pcs.removePropertyChangeListener(l);
    }

    public void addVetoableChangeListener(VetoableChangeListener l) {
        vcs.addVetoableChangeListener(l);
    }

    public void removeVetoableChangeListener(VetoableChangeListener l) {
        vcs.removeVetoableChangeListener(l);
    }
}
