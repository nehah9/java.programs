import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
public class FrameEx {
    public static void main(String[] args) {

        JFrame frame=new JFrame();
        frame.setTitle("My First Frame");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        frame.setSize(400,400);
        frame.setResizable(false);

        frame.setVisible(true);
        ImageIcon image=new ImageIcon("flower.jpeg");
        frame.setIconImage(image.getImage());
        frame.getContentPane().setBackground(Color.green);
        

    }
}