package unit3.customizer;

import javax.swing.*;
import java.awt.*;
import java.beans.*;

public class CustomizerDemo {
    public static void main(String[] args) throws IntrospectionException {
        ServerSettingsBean bean = new ServerSettingsBean();
        BeanInfo info = Introspector.getBeanInfo(ServerSettingsBean.class);
        Class<?> customizerClass = info.getBeanDescriptor().getCustomizerClass();

        System.out.println("Registered Customizer: " + customizerClass.getName());

        if (!GraphicsEnvironment.isHeadless()) {
            SwingUtilities.invokeLater(() -> {
                try {
                    Customizer customizer = (Customizer) customizerClass.getDeclaredConstructor().newInstance();
                    customizer.setObject(bean);
                    customizer.addPropertyChangeListener(evt ->
                            System.out.println("Updated Bean State: " + bean));

                    JFrame frame = new JFrame("Bean Customizer Host");
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.add((Component) customizer);
                    frame.pack();
                    frame.setLocationRelativeTo(null);
                    frame.setVisible(true);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });
        } else {
            bean.setServerName("prod-db-01");
            bean.setMaxConnections(250);
            System.out.println("Headless mode state: " + bean);
        }
    }
}
