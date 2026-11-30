package unit3.customizer;

import javax.swing.*;
import java.awt.*;
import java.beans.*;

public class ServerSettingsCustomizer extends JPanel implements Customizer {
    private ServerSettingsBean targetBean;
    private final JTextField nameField = new JTextField(15);
    private final JTextField connField = new JTextField(15);
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public ServerSettingsCustomizer() {
        setLayout(new GridLayout(3, 2, 8, 8));
        add(new JLabel("Server Name:"));
        add(nameField);
        add(new JLabel("Max Connections:"));
        add(connField);

        JButton applyBtn = new JButton("Apply Settings");
        applyBtn.addActionListener(e -> applyChanges());
        add(new JLabel());
        add(applyBtn);
    }

    @Override
    public void setObject(Object bean) {
        if (!(bean instanceof ServerSettingsBean)) {
            throw new IllegalArgumentException("Expected ServerSettingsBean");
        }
        this.targetBean = (ServerSettingsBean) bean;
        nameField.setText(targetBean.getServerName());
        connField.setText(String.valueOf(targetBean.getMaxConnections()));
    }

    private void applyChanges() {
        if (targetBean == null) return;
        String oldName = targetBean.getServerName();
        int oldConn = targetBean.getMaxConnections();

        String newName = nameField.getText().trim();
        int newConn = Integer.parseInt(connField.getText().trim());

        targetBean.setServerName(newName);
        targetBean.setMaxConnections(newConn);
        pcs.firePropertyChange(null, null, targetBean);
        System.out.println("Customizer applied: name (" + oldName + " -> " + newName +
                "), maxConnections (" + oldConn + " -> " + newConn + ")");
    }

    @Override
    public void addPropertyChangeListener(PropertyChangeListener l) { pcs.addPropertyChangeListener(l); }

    @Override
    public void removePropertyChangeListener(PropertyChangeListener l) { pcs.removePropertyChangeListener(l); }
}
