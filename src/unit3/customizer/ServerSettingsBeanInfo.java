package unit3.customizer;

import java.beans.*;

public class ServerSettingsBeanInfo extends SimpleBeanInfo {
    @Override
    public BeanDescriptor getBeanDescriptor() {
        BeanDescriptor bd = new BeanDescriptor(ServerSettingsBean.class, ServerSettingsCustomizer.class);
        bd.setDisplayName("Server Settings Bean");
        return bd;
    }
}
