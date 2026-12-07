package GraphicsJava2D;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Ploygons extends JPanel {
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        int xv[]={20,40,70,88,43};
        int yv[]={77,44,89,23,60};
        Polygon p1=new Polygon(xv,yv,5);
        g.drawPolygon(p1);
        g.setColor(Color.RED);
        Polygon p2=new Polygon();
        p2.addPoint(200,40);
        p2.addPoint(175,99);
        p2.addPoint(143,76);
        p2.addPoint(157,27);
        g.fillPolygon(p2);

        g.setColor(Color.black);
        int xval[]={200,30};
        int yval[]={2,60};
        g.drawPolyline(xval,yval,2);


    }

     public static void main(String[]args)
    {
        JFrame frame= new JFrame("Drawing lines ,rectangles and ovals");
        
         Ploygons f=new Ploygons();
       
        frame.add(f);
        frame.setSize(400,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(3);
    }
    
}
