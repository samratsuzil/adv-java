package unit3.api;

import java.beans.*;
import java.io.IOException;

public class JavaBeansApiDemo {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Object obj = Beans.instantiate(
                JavaBeansApiDemo.class.getClassLoader(),
                "com.advjava.unit3.api.NoteBean");

        if (obj instanceof NoteBean) {
            NoteBean note = (NoteBean) obj;
            note.setPriority(3);
            note.setSummary("Review JavaBeans API");

            PropertyEditor intEditor = PropertyEditorManager.findEditor(int.class);
            if (intEditor != null) {
                intEditor.setValue(note.getPriority());
                System.out.println("Priority as text: " + intEditor.getAsText());
            }

            System.out.println("Bean instance: " + note.getSummary() + " (priority=" + note.getPriority() + ")");
        }
    }
}
