import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.event.*;

import static javax.swing.BoxLayout.*;

void main() {
    JFrame frame = new JFrame("Layout Management Example");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(500, 300);

    // The frame uses BorderLayout by default
    frame.setLayout(new BorderLayout());

    // 1. Create a "Toolbar" Panel using FlowLayout
    JPanel topPanel = new JPanel();
    topPanel.setLayout(new BorderLayout()); // Align items to the left
    topPanel.setBackground(Color.LIGHT_GRAY);

    // Add buttons to the FlowLayout panel
    topPanel.add(new JButton("New"),BorderLayout.NORTH);
    topPanel.add(new JButton("Open"),BorderLayout.CENTER);
    topPanel.add(new JButton("Save"), BorderLayout.SOUTH);

    // 2. Create a main content component
    JTextArea contentArea = new JTextArea("Main content goes here...");

    // 3. Assemble the frame using BorderLayout regions
    frame.add(topPanel, BorderLayout.WEST); // Toolbar at the top
    frame.add(new JScrollPane(contentArea), BorderLayout.CENTER); // Content in the middle

    frame.setVisible(true);
}
