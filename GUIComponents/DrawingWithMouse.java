import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
public class DrawingWithMouse extends JPanel{
    int pointcount=0;
    Point points[]=new Point[10000];
     public void paintComponent(Graphics g)
        {
            super.paintComponent(g);
            for(int i=0;i<pointcount;i++)
            {
                g.fillOval(points[i].x,points[i].y,4,4);
            }
        }

    DrawingWithMouse()
    {
       addMouseMotionListener(new  MouseAdapter()
    {
        public void mouseDragged(MouseEvent e)
        {
            if(pointcount<points.length)
            {
                points[pointcount]=e.getPoint();
                pointcount++;
                repaint();
            }
        }
    });
    }
    public static void main(String[]args)
    {
        JFrame  f=new JFrame();
        f.setLayout(new BorderLayout());
        DrawingWithMouse p=new DrawingWithMouse();
        f.add(p,BorderLayout.CENTER);
        f.add(new JLabel("Dragge Mouse To Draw"),BorderLayout.SOUTH);
        f.setSize(300,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
    }
    
    
}