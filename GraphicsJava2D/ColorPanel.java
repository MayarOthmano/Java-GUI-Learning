package GraphicsJava2D;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class ColorPanel extends JPanel {
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        this.setBackground(Color.BLACK);

        g.setColor(Color.RED);
        g.fillRect(15,25,100,20);
        g.drawString("COLOr"+g.getColor(),130,40);
        
        
        g.setColor(Color.GREEN);
        g.fillRect(15,50,100,20);
        g.drawString("COLOr"+g.getColor(),130,55);

        g.setColor(Color.BLUE);
        g.fillRect(15,75,100,20);
        g.drawString("COLOr"+g.getColor(),130,70);

        Color color =Color.MAGENTA;
        g.setColor(color);
        g.fillRect(15,90,100,20);
        g.drawString("COLOr"+g.getColor(),130,90);

        
    }

    public static void main(String[]args)
    {
        JFrame frame= new JFrame("Using Color");
        
        ColorPanel f=new ColorPanel();
       
        frame.add(f);
        frame.setSize(400,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(3);
        


    }
    
}
