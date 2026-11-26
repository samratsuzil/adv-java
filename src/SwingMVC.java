import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

void main() {
    JFrame frame = new JFrame("MVC JTable Example");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(400, 200);

    // 1. The MODEL: Holds the data and defines columns
    String[] columnNames = {"ID", "Name", "Role"};
    DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

    // Updating the data purely via the model
    tableModel.addRow(new Object[]{"1", "Alice", "Developer"});
    tableModel.addRow(new Object[]{"2", "Bob", "Designer"});
    tableModel.addRow(new Object[]{"3", "Charlie", "Manager"});

    // 2. The VIEW/CONTROLLER (UI Delegate): The visual representation
    // We pass the Model into the View
    JTable table = new JTable(tableModel);

    // Adding the table to a scroll pane, then to the frame
    JScrollPane scrollPane = new JScrollPane(table);
    frame.add(scrollPane, BorderLayout.CENTER);

    frame.setSize(400, 300);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
}
