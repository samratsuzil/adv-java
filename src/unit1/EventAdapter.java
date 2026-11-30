import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

void main() {
    JFrame frame = new JFrame("Event Adapters");

    JButton button = new JButton("Click Me!");

    // Register an adapter to handle the click event
    button.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            System.out.println("Mouse clicked via Adapter!");
        }

    });

    frame.add(button);

    frame.setSize(400, 300);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Make the frame visible after setting everything up
    frame.setVisible(true);
}
