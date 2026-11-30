package unit3.beaninfo;

import java.beans.*;

public class BeanInfoDemo {
    public static void main(String[] args) throws IntrospectionException {
        BeanInfo info = Introspector.getBeanInfo(AccountBean.class, Object.class);
        System.out.println("Bean Display Name: " + info.getBeanDescriptor().getDisplayName());

        System.out.println("Exposed Properties:");
        for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
            System.out.println(" - " + pd.getName() + " (" + pd.getDisplayName() + ")");
        }

        System.out.println("Exposed Methods:");
        for (MethodDescriptor md : info.getMethodDescriptors()) {
            System.out.println(" - " + md.getName());
        }
    }
}
