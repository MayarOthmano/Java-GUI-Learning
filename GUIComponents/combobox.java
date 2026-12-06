import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class combobox extends JFrame {
    String name[]={"black","Blue","Pink","Red"};
    JComboBox Emoji=new JComboBox(name);
    ImageIcon emo []={new ImageIcon("GUIComponents/image/black.png"),new ImageIcon("GUIComponents/image/blue.png"),new ImageIcon("GUIComponents/image/pink.png"),new ImageIcon("GUIComponents/image/red.png")};
    JLabel l=new JLabel(emo[0]);
    
    combobox()
    {
        super("using Combo Box");

        add(l);
        add(Emoji);
        Emoji.setMaximumRowCount(3);
        Emoji.addItemListener(new ItemListener(){
            public void itemStateChanged(ItemEvent e)
            {
                if(e.getStateChange()==ItemEvent.SELECTED)
                {
                    l.setIcon(emo[Emoji.getSelectedIndex()]);
                }

            }
    });

       


    }
    public static void main(String []args)
    {
        combobox f=new combobox();
        f.setSize(300,300);
        f.setVisible(true);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(3);
    }
    
}
