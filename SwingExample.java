import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.Color;

public class SwingExample {
    public static void main(String[] args) {
        // Create JLabel
        JLabel label = new JLabel();
        ImageIcon image = new ImageIcon("icon.jpg"); // your image path
        Border border = BorderFactory.createLineBorder(Color.red);

        // Label properties
        label.setText("JAVA PROGRAMMING");
        label.setIcon(image);
        label.setHorizontalTextPosition(JLabel.CENTER); // Text relative to image
        label.setVerticalTextPosition(JLabel.TOP);
        label.setForeground(Color.green);
        label.setFont(new Font("MV Boli", Font.PLAIN, 20));
        label.setBorder(border);
        label.setIconTextGap(-15);
        label.setHorizontalAlignment(JLabel.CENTER); // label alignment in frame
        label.setVerticalAlignment(JLabel.CENTER); 
        label.setBackground(Color.black);
        label.setOpaque(true);

        // Create JFrame
        JFrame frame = new JFrame();
        frame.setTitle("JAVA PROGRAMMING");
        frame.setSize(300, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        // Add label to frame
        frame.add(label);

        // Set frame icon
        frame.setIconImage(image.getImage());

        // Set frame background color
        frame.getContentPane().setBackground(Color.green);

        // Make frame visible
        frame.setVisible(true);
    }
}