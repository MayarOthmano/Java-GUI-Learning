import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import java.awt.*;
import java.awt.event.*;
public class list extends JFrame {
    String color[]={"Black","Red","Green","Blue","White","Pink","Yellow"};
    JList l=new JList(color);
    Color colors[]={Color.BLACK,Color.RED,Color.GREEN,Color.BLUE,Color.WHITE,Color.PINK,Color.YELLOW};
    
    list()
    {
        super("using list");
        add(l);
        l.setVisibleRowCount(5);
        l.setFixedCellWidth(100);
         l.setFixedCellHeight(30);
        l.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
       add(new JScrollPane(l));
        l.addListSelectionListener(new ListSelectionListener()
    {
        public void valueChanged(ListSelectionEvent e)
        {
           getContentPane().setBackground(colors[l.getSelectedIndex()]);
        }
    } );
    }
    public static void main(String[]args)
    {
        list f=new list();
        f.setSize(300,300);
        f.setVisible(true);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(3);
    }
    
}
