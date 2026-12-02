
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Tutorial2 {

    public Tutorial2() {

        // Create the main window
        JFrame frame = new JFrame("Swing Tutorial 2");

        // Set window properties
        frame.setSize(400, 300);
        frame.setLayout(null);

        // Create a Label
        JLabel label = new JLabel("Welcome to Tutorial 2!");
        label.setBounds(120, 50, 150, 30);

        // Create a Button
        JButton button = new JButton("Click Me");
        button.setBounds(130, 100, 100, 40);

        // Add components to the frame
        frame.add(label);
        frame.add(button);

        // Close the program when the window closes
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Make the window visible
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new Tutorial2();
    }
}