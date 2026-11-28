import java.awt.*;
import javax.swing.*;

public class DrawShapes extends JPanel {
    Font font;
    Color blackColor;
    Color grayColor;
    Color backgroundColor;

    public DrawShapes() {
        font = new Font("Arial", Font.ITALIC, 18);
        blackColor = Color.black;
        backgroundColor = Color.white;
        grayColor = Color.gray;
        setBackground(backgroundColor);
    }

    @Override
    protected void paintComponent(Graphics graph) {
        super.paintComponent(graph);
        graph.setFont(font);
        graph.setColor(blackColor);
        graph.drawString("Draw Shapes", 90, 20);
        
        graph.setColor(grayColor);
        graph.drawRect(120, 120, 120, 120);
        graph.fillRect(115, 115, 90, 90);
        
        graph.setColor(blackColor);
        graph.fillArc(110, 110, 50, 50, 0, 360);
        
        graph.setColor(Color.darkGray);
        graph.drawRect(50, 50, 50, 50);
        graph.fillRect(50, 50, 60, 60);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Draw Shapes");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new DrawShapes());
        frame.setSize(300, 300);
        frame.setVisible(true);
    }
}