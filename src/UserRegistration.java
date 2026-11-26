import javax.swing.*;
import java.awt.*;

void main() {
    JFrame frame = new JFrame("User Registration");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(350, 250);

    // Using a GridLayout (5 rows, 2 columns) for neat form alignment
    frame.setLayout(new GridLayout(5, 2, 5, 5));

    // 1. Text Field for Name
    frame.add(new JLabel(" Full Name:"));
    JTextField nameField = new JTextField();
    frame.add(nameField);

    // 2. Combo Box for Department Selection
    frame.add(new JLabel(" Department:"));
    String[] departments = {"IT", "HR", "Finance", "Marketing"};
    JComboBox<String> deptBox = new JComboBox<>(departments);
    frame.add(deptBox);

    // 3. Radio Buttons for Employment Type
    frame.add(new JLabel(" Type:"));
    JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JRadioButton fullTime = new JRadioButton("Full-Time");
    JRadioButton partTime = new JRadioButton("Part-Time");

    // Grouping ensures only one can be selected at a time
    ButtonGroup typeGroup = new ButtonGroup();
    typeGroup.add(fullTime);
    typeGroup.add(partTime);
    fullTime.setSelected(true); // Default selection

    radioPanel.add(fullTime);
    radioPanel.add(partTime);
    frame.add(radioPanel);

    // 4. Checkbox for Newsletter
    frame.add(new JLabel("")); // Empty cell for spacing
    JCheckBox newsletterBox = new JCheckBox("Subscribe to Newsletter");
    frame.add(newsletterBox);

    // 5. Submit Button
    frame.add(new JLabel("")); // Empty cell for spacing
    JButton submitBtn = new JButton("Register");
    frame.add(submitBtn);

    frame.setVisible(true);
}
