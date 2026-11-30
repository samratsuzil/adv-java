package unit3.customizer;

import java.beans.*;
import java.io.Serializable;

public class ServerSettingsBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String serverName;
    private int maxConnections;
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public ServerSettingsBean() {
        this.serverName = "app-node-1";
        this.maxConnections = 100;
    }

    public String getServerName() { return serverName; }
    public void setServerName(String serverName) {
        String old = this.serverName;
        this.serverName = serverName;
        pcs.firePropertyChange("serverName", old, serverName);
    }

    public int getMaxConnections() { return maxConnections; }
    public void setMaxConnections(int maxConnections) {
        int old = this.maxConnections;
        this.maxConnections = maxConnections;
        pcs.firePropertyChange("maxConnections", old, maxConnections);
    }

    public void addPropertyChangeListener(PropertyChangeListener l) { pcs.addPropertyChangeListener(l); }
    public void removePropertyChangeListener(PropertyChangeListener l) { pcs.removePropertyChangeListener(l); }

    @Override
    public String toString() {
        return "ServerSettingsBean{serverName='" + serverName + "', maxConnections=" + maxConnections + "}";
    }
}
