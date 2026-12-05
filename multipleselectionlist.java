import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
public class multipleselectionlist extends JFrame{
  
   JButton b=new JButton("Copy>>");
   String name[]={"Mayar","Abd","Ruba","Othman","Reem","Sara"};
    JList l1=new JList(name);
   JList l2=new JList();


    multipleselectionlist()
    {
        super("using  multiple selection list");
        l1.setVisibleRowCount(3);
        l1.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        add(new JScrollPane(l1));
        add(b);
        add(new JScrollPane(l2));
        l2.setVisibleRowCount(3);
        l2.setFixedCellWidth(100);
        l2.setFixedCellHeight(20);
        l2.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
       

        b.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e)
            {
                l2.setListData(l1.getSelectedValues());
            }

        });

    }
     public static void main(String[]args)
    {
         multipleselectionlist f=new multipleselectionlist();
        f.setSize(300,300);
        f.setVisible(true);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(3);
    }
    
    
}
