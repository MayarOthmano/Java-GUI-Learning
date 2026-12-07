package GraphicsJava2D;

import javax.sound.sampled.Line;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.awt.event.*;

public class shapes extends JPanel {
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
       

        Graphics2D g2d=(Graphics2D)g;
        g2d.setPaint(new GradientPaint(5,30,Color.black,35,100,Color.red,true));
        g2d.draw(new Line2D.Double(300,30,230,150));
        g2d.fill(new Arc2D.Double(50,50,150,100,0,90,Arc2D.CHORD));
        g2d.fill(new Rectangle2D.Double(80,30,65,100));
        g2d.draw(new RoundRectangle2D.Double(155,3,75,100,50,700));
       

    }
    public static void main(String[]args)
    {
        JFrame frame= new JFrame("Drawing 2D shapes");
        
         shapes f=new shapes();
       
        frame.add(f);
        frame.setSize(400,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(3);
    }
    
}
