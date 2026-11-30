package unit3.persistence;

import java.io.Serializable;

public class ConfigBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String host;
    private int port;
    private transient String sessionToken; // Excluded from binary serialization

    public ConfigBean() {
        this.host = "localhost";
        this.port = 8080;
        this.sessionToken = "TEMP-TOKEN";
    }

    public String getHost() { return host; }
    public void setHost(String host) { this.host = host; }

    public int getPort() { return port; }
    public void setPort(int port) { this.port = port; }

    public String getSessionToken() { return sessionToken; }
    public void setSessionToken(String sessionToken) { this.sessionToken = sessionToken; }

    @Override
    public String toString() {
        return "ConfigBean{host='" + host + "', port=" + port + ", sessionToken='" + sessionToken + "'}";
    }
}
