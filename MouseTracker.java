import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
public class MouseTracker extends JFrame {
    JPanel mousepanel=new JPanel();
    JLabel status=new JLabel("Mouse OutSide JPanel");
   
    private class Mousehandler implements MouseListener,MouseMotionListener
    {
        public void mouseClicked(MouseEvent e){
            status.setText("Clicked ");
        }
        public void mousePressed(MouseEvent e){
            status.setText("Pressed ");
        }

        public void mouseReleased(MouseEvent e){
            status.setText("Released ");
        }

        public void mouseEntered(MouseEvent e){
            status.setText("Entered");
            mousepanel.setBackground(Color.BLACK);
        }

        public void mouseExited(MouseEvent e){
            status.setText("Exited ");
            mousepanel.setBackground(Color.RED);
        }

        public void mouseDragged(MouseEvent e){
            status.setText("Dragged ");
        }

        public void mouseMoved(MouseEvent e){
            status.setText("Moved ");
        }


    }
    MouseTracker()
    {
        super("Mouse Tracker ");
        add(mousepanel,BorderLayout.CENTER);
        add(status,BorderLayout.SOUTH);
        mousepanel.addMouseListener(new Mousehandler());
        mousepanel.addMouseMotionListener(new Mousehandler());
    }
     public static void main(String[]args)
    {
        MouseTracker  f=new MouseTracker ();
        f.setSize(300,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
    }
    
}
