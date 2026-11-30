package unit3.writing;

import java.beans.*;
import java.io.Serializable;

public class TaskTimerBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String taskName;
    private int durationMinutes;
    private boolean completed;

    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private final VetoableChangeSupport vcs = new VetoableChangeSupport(this);

    public TaskTimerBean() {
        this.taskName = "Untitled Task";
        this.durationMinutes = 25;
        this.completed = false;
    }

    public String getTaskName() { return taskName; }
    public void setTaskName(String taskName) {
        String oldName = this.taskName;
        this.taskName = taskName;
        pcs.firePropertyChange("taskName", oldName, taskName);
    }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) throws PropertyVetoException {
        int oldDuration = this.durationMinutes;
        vcs.fireVetoableChange("durationMinutes", oldDuration, durationMinutes);
        this.durationMinutes = durationMinutes;
        pcs.firePropertyChange("durationMinutes", oldDuration, durationMinutes);
    }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) {
        boolean oldStatus = this.completed;
        this.completed = completed;
        pcs.firePropertyChange("completed", oldStatus, completed);
    }

    public void addPropertyChangeListener(PropertyChangeListener l) { pcs.addPropertyChangeListener(l); }
    public void removePropertyChangeListener(PropertyChangeListener l) { pcs.removePropertyChangeListener(l); }

    public void addVetoableChangeListener(VetoableChangeListener l) { vcs.addVetoableChangeListener(l); }
    public void removeVetoableChangeListener(VetoableChangeListener l) { vcs.removeVetoableChangeListener(l); }

    public void markDone() {
        setCompleted(true);
    }
}
