import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
public class KeyEventHandling extends JFrame implements KeyListener{
    String line1="";
    String line2="";
    String line3="";
    JTextArea a=new JTextArea(10,15);

    KeyEventHandling()
    {
        a.setEnabled(false);
        a.setDisabledTextColor(Color.RED);
        add(a);
        addKeyListener(this);

    }
        public void keyPressed(KeyEvent e)
        {
            line1="Key Pressed "+e.getKeyText(e.getKeyCode());
            settextline2and3(e);
        }
         public void keyReleased(KeyEvent e)
        {
            line1="Key Clicked "+e.getKeyText(e.getKeyCode());
            settextline2and3(e);
        }
         public void keyTyped(KeyEvent e)
        {
        line1="Key Typed "+e.getKeyChar();
        settextline2and3(e);
        }
        public void settextline2and3(KeyEvent e)
        {
            if(e.isActionKey())
            {
                line2="This is Action Key";

            }
            else{
                 line2="This is not Action Key";
            }
            a.setText(line1+"\n"+line2+"\n"+line3);
        }
       


    
    public static void main(String[]args)
    {
        KeyEventHandling  f=new KeyEventHandling();
        f.setLayout(new FlowLayout());
        f.setSize(300,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
    }
    
}
