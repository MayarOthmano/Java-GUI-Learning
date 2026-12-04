import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class frame
{
    JFrame f =new JFrame("use radiobutton");

    JTextField t=new JTextField("Watch The Font Style");
    Font plain=new Font("serif",Font.PLAIN,14);
    Font bold=new Font("serif",Font.BOLD,14);
    Font italic=new Font("serif",Font.ITALIC,14);
    Font bold_italic=new Font("serif",Font.BOLD+Font.ITALIC,14);

    JRadioButton boldr=new JRadioButton("BOLD");
    JRadioButton italicr=new JRadioButton("ITALIC");
    JRadioButton plainr=new JRadioButton("PLAIN");
    JRadioButton bold_italicr=new JRadioButton("BOLD/ITALIC");

    ButtonGroup g=new ButtonGroup();

    private class radiobuttonhandler implements ItemListener
    {
         Font font;
        public radiobuttonhandler(Font f)
        {
            font=f;
        }
        public void itemStateChanged(ItemEvent e)
        {
            t.setFont(font);

        }
    }
    frame()
    {
        f.setSize(300,300);
       
        f.setLayout(new FlowLayout());
        f.add(t);

        g.add(boldr);
        g.add(italicr);
        g.add(plainr);
        g.add(bold_italicr);


        f.add(boldr);
        f.add(italicr);
        f.add(plainr);
        f.add(bold_italicr);

       
        t.setFont(plain);

        boldr.addItemListener(new radiobuttonhandler(bold));
        italicr.addItemListener(new radiobuttonhandler(italic));
        plainr.addItemListener(new radiobuttonhandler(plain));
        bold_italicr.addItemListener(new radiobuttonhandler(bold_italic));



         f.setVisible(true);

    }

    
}
public class jradio {

    public static void main(String[]args)
    {
        frame radio=new frame();

    }
    
}
