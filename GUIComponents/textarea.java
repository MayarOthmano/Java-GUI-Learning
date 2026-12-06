import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class textarea extends JFrame implements ActionListener{
    

    String s="My Name "+"\n"+"Is"+"\n"+"Mayar";
    JTextArea t1=new JTextArea(s,10,15);
    JTextArea t2=new JTextArea(10,10);
    Box box=Box.createHorizontalBox();

    JButton b=new JButton("Copy>>");

    public void actionPerformed(ActionEvent e)
    {
        t2.setText(t1.getSelectedText());
    }
    textarea()
    {
        super("Using Text Area");
        box.add(t1);
        box.add(b);
        b.addActionListener(this);
        box.add(new JScrollPane(t2));
        
        add(box);


    }
    public static void main(String[]args)
     {
    
      textarea f=new textarea();
       f.setLayout(new FlowLayout());
        f.setSize(400,400);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
     }
}
