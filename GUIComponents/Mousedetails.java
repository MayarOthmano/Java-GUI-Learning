import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
public class Mousedetails extends JFrame {
    
    JLabel status=new JLabel("Click The Mouse");
    private class handler extends MouseAdapter{
        public void mouseClicked(MouseEvent e)
        {
            if(e.isMetaDown())
            {
                status.setText("Right Mouse Button"+e.getClickCount()+"time s");
            }
            else if (e.isAltDown())
            {
                status.setText("Middle Mouse Button"+e.getClickCount()+"time s");

            }
            else
            {
                status.setText("Left Mouse Button"+e.getClickCount()+"time s");

            }
        }
    }
    Mousedetails()
    {
        add(status,BorderLayout.SOUTH);
        addMouseListener(new handler());
    }
     public static void main(String[]args)
    {
        Mousedetails  f=new Mousedetails();
        f.setSize(300,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
    }
    
    
}
