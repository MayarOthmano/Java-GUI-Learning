import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class frame{
    JFrame f=new JFrame("using checkboox");
    JTextField t1=new JTextField("Watch the fotn style change ");
    JCheckBox bold=new JCheckBox("Bold");
    JCheckBox Italic=new JCheckBox("Italic");

    private class checkboxhandler implements ItemListener
    {
        public void itemStateChanged(ItemEvent e)
        {
             int valbold;
             int valitalic;

            
               valbold=bold.isSelected() ?Font.BOLD : Font.PLAIN;
           
                valitalic=Italic.isSelected() ?Font.ITALIC : Font.PLAIN;
           
            t1.setFont(new Font("serif",valbold+valitalic,14));
        }
    }


    frame()
    {
        f.setSize(300,300);
        f.setVisible(true);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(3);

        f.add(t1);
        f.add(bold);
        f.add(Italic);

        bold.addItemListener(new checkboxhandler());
        Italic.addItemListener(new checkboxhandler());
        



    }
}

public class jcheckbox{

    public static void main(String[]args)
    {
        frame window=new frame();

    }
}