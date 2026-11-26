import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;

void main() {
    JFrame frame = new JFrame("Event Listener");

    JButton button = new JButton("Click Me!");

    // Register an adapter to handle the click event
    button.addMouseListener(new MouseListener() {
        @Override
        public void mouseClicked(MouseEvent e) {
            System.out.println("Mouse clicked via Listener!");
        }
        public void mousePressed(MouseEvent e) {
            System.out.println("Mouse pressed via Listener!");
        }
        public void mouseReleased(MouseEvent e) {

            System.out.println("Mouse released via Listener!");
        }
        public void mouseEntered(MouseEvent e) {
            System.out.println("Mouse entered via Listener!");

        }
        public void mouseExited(MouseEvent e) {
            System.out.println("Mouse exited via Listener!");
        }
    });

    frame.add(button);

    frame.setSize(400, 300);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Make the frame visible after setting everything up
    frame.setVisible(true);
}
