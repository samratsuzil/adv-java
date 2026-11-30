package unit3.beaninfo;

import java.beans.*;

public class AccountBeanBeanInfo extends SimpleBeanInfo {

    @Override
    public BeanDescriptor getBeanDescriptor() {
        BeanDescriptor bd = new BeanDescriptor(AccountBean.class);
        bd.setDisplayName("Bank Account Component");
        bd.setShortDescription("Manages account number and balance.");
        return bd;
    }

    @Override
    public PropertyDescriptor[] getPropertyDescriptors() {
        try {
            PropertyDescriptor accNoProp = new PropertyDescriptor("accountNumber", AccountBean.class);
            accNoProp.setDisplayName("Account Number");

            PropertyDescriptor balanceProp = new PropertyDescriptor("balance", AccountBean.class);
            balanceProp.setDisplayName("Current Balance");

            // Expose only accountNumber and balance (hiding internalAuditCode)
            return new PropertyDescriptor[]{accNoProp, balanceProp};
        } catch (IntrospectionException e) {
            throw new IllegalStateException("Failed to build PropertyDescriptors", e);
        }
    }

    @Override
    public MethodDescriptor[] getMethodDescriptors() {
        try {
            MethodDescriptor depositMd = new MethodDescriptor(
                    AccountBean.class.getMethod("deposit", double.class));
            return new MethodDescriptor[]{depositMd};
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException("Method not found", e);
        }
    }
}
