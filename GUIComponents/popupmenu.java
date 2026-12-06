import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
public class popupmenu extends JFrame {
    JPopupMenu p=new JPopupMenu();
    JRadioButtonMenuItem color[]={new JRadioButtonMenuItem("Black"),new JRadioButtonMenuItem("Red"),new JRadioButtonMenuItem("Blue")};
    Color colorvalue[]={Color.BLACK,Color.RED,Color.BLUE};

    ButtonGroup g=new ButtonGroup();
    private class handler implements ItemListener
    {
        public void itemStateChanged(ItemEvent e)
        {
            for(int i=0;i<color.length;i++)
        {
            if(e.getStateChange()==ItemEvent.SELECTED&&e.getSource()==color[i])
            {
             getContentPane().setBackground(colorvalue[i]);
            }
        }
           
        }
    }
    private void ch(MouseEvent e)
        {
            if(e.isPopupTrigger())
            {
                p.show(e.getComponent(),e.getX(),e.getY());
            }
        }
    popupmenu()
    {
        super("using popupmenu");
        for(int i=0;i<color.length;i++)
        {
            p.add(color[i]);
            g.add(color[i]);
            color[i].addItemListener(new handler());
        }
       color[0].setSelected(true);
       getContentPane().setBackground(Color.BLACK);
        getContentPane().addMouseListener(new MouseAdapter()
        {
            public void mousePressed(MouseEvent e)
            {
                ch(e);
            }
             public void mouseReleased(MouseEvent e)
            {
                ch(e);
            }


        });
        

    }
    public static void main(String[]args)
    {
       popupmenu m=new popupmenu();
        m.setSize(300,600);
        m.setVisible(true);
    }
    
}
