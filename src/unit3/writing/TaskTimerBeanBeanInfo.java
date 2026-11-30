package unit3.writing;

import java.beans.*;

public class TaskTimerBeanBeanInfo extends SimpleBeanInfo {
    @Override
    public PropertyDescriptor[] getPropertyDescriptors() {
        try {
            PropertyDescriptor namePd = new PropertyDescriptor("taskName", TaskTimerBean.class);
            namePd.setDisplayName("Task Name");

            PropertyDescriptor durationPd = new PropertyDescriptor("durationMinutes", TaskTimerBean.class);
            durationPd.setDisplayName("Duration (Minutes)");

            PropertyDescriptor completedPd = new PropertyDescriptor("completed", TaskTimerBean.class);
            completedPd.setDisplayName("Completed");

            return new PropertyDescriptor[]{namePd, durationPd, completedPd};
        } catch (IntrospectionException e) {
            throw new IllegalStateException(e);
        }
    }
}
