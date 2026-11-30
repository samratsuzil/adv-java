package unit3.api;

import java.io.Serializable;

public class NoteBean implements Serializable {
    private static final long serialVersionUID = 1L;
    private String summary;
    private int priority;

    public NoteBean() {
        this.summary = "";
        this.priority = 1;
    }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
}
