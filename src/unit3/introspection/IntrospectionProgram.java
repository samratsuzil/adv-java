package unit3.introspection;

import java.beans.*;
import java.lang.reflect.Method;

public class IntrospectionProgram {
    public static void main(String[] args) throws IntrospectionException {
        BeanInfo beanInfo = Introspector.getBeanInfo(SampleCourseBean.class, Object.class);

        System.out.println("--- Discovered Properties ---");
        for (PropertyDescriptor pd : beanInfo.getPropertyDescriptors()) {
            Method read = pd.getReadMethod();
            Method write = pd.getWriteMethod();
            System.out.printf("Name: %-12s Type: %-10s Read: %-18s Write: %-18s%n",
                    pd.getName(),
                    pd.getPropertyType() != null ? pd.getPropertyType().getSimpleName() : "N/A",
                    read != null ? read.getName() : "none",
                    write != null ? write.getName() : "none");
        }

        System.out.println("\n--- Discovered Event Sets ---");
        for (EventSetDescriptor esd : beanInfo.getEventSetDescriptors()) {
            System.out.println("Event Set: " + esd.getName() +
                    " | Listener: " + esd.getListenerType().getSimpleName());
        }

        System.out.println("\n--- Discovered Public Methods ---");
        for (MethodDescriptor md : beanInfo.getMethodDescriptors()) {
            System.out.println("Method: " + md.getName() + "()");
        }
    }
}
