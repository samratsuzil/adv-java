package unit3.writing;

import java.beans.PropertyVetoException;

public class TaskTimerDriver {
    public static void main(String[] args) {
        TaskTimerBean timer = new TaskTimerBean();

        timer.addVetoableChangeListener(evt -> {
            if ("durationMinutes".equals(evt.getPropertyName())) {
                int mins = (Integer) evt.getNewValue();
                if (mins <= 0 || mins > 480) {
                    throw new PropertyVetoException("Duration must be between 1 and 480 minutes", evt);
                }
            }
        });

        timer.addPropertyChangeListener(evt -> System.out.println(
                "Event [" + evt.getPropertyName() + "]: " + evt.getOldValue() + " -> " + evt.getNewValue()));

        timer.setTaskName("Prepare Lecture Lab");
        try {
            timer.setDurationMinutes(60);
            timer.setDurationMinutes(-10); // Vetoed
        } catch (PropertyVetoException e) {
            System.out.println("Veto caught: " + e.getMessage());
        }
        timer.markDone();
    }
}
