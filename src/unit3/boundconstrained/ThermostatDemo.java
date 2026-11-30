package unit3.boundconstrained;

import java.beans.PropertyVetoException;

public class ThermostatDemo {
    public static void main(String[] args) {
        ThermostatBean thermostat = new ThermostatBean();

        // Constrained listener: allow only 15C to 30C
        thermostat.addVetoableChangeListener(evt -> {
            if ("targetTemperature".equals(evt.getPropertyName())) {
                int proposed = (Integer) evt.getNewValue();
                if (proposed < 15 || proposed > 30) {
                    throw new PropertyVetoException(
                            "Temperature " + proposed + "C is outside safe range (15C-30C)", evt);
                }
            }
        });

        // Bound listener: log confirmed changes
        thermostat.addPropertyChangeListener(evt -> System.out.printf(
                "Thermostat updated [%s]: %s -> %s%n",
                evt.getPropertyName(), evt.getOldValue(), evt.getNewValue()));

        try {
            thermostat.setTargetTemperature(25); // Accepted
            thermostat.setTargetTemperature(40); // Vetoed!
        } catch (PropertyVetoException ex) {
            System.out.println("Change rejected: " + ex.getMessage());
        }

        System.out.println("Current Target Temp: " + thermostat.getTargetTemperature() + "C");
    }
}
