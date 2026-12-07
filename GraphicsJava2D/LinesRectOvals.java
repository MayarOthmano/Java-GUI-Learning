package GraphicsJava2D;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LinesRectOvals extends JPanel {
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        this.setBackground(Color.WHITE);
        g.setColor(Color.RED);


        g.drawLine(5,30,380,30);
         g.setColor(Color.green);
        g.drawRect(5,40,90,55);
        g.fillRect(100,40,90,55);
         g.setColor(Color.blue);
         g.draw3DRect(5,100,90,55,true);
        g.fill3DRect(100,100,90,55,true);
         g.setColor(Color.black);
        g.drawOval(195,100,90,55);
        g.fillOval(290,100,90,55);




        
    }
    public static void main(String[]args)
    {
        JFrame frame= new JFrame("Drawing lines ,rectangles and ovals");
        
         LinesRectOvals f=new LinesRectOvals();
       
        frame.add(f);
        frame.setSize(400,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(3);
        


    }
   
}
