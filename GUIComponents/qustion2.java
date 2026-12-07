import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class qustion2 extends JFrame {
    JLabel grade=new JLabel("Grade");
    JTextField t=new JTextField(15);
    JRadioButton it=new JRadioButton ("IT Student");
    JRadioButton  nonit=new JRadioButton ("NON IT Student");
    ButtonGroup g=new ButtonGroup();
    JButton newgrade=new JButton("Grade After Bunos");
    qustion2()
    {
        add(grade);
        add(t);
        add(it);
        add(nonit);
        g.add(it);
        g.add(nonit);
        add(newgrade);
        newgrade.addActionListener(new ActionListener()
    {
        public void actionPerformed(ActionEvent e)
        {
             int g= Integer.parseInt(t.getText());
            if(it.isSelected())
            {
               
                JOptionPane.showMessageDialog(null,g+3);
            }
            else if(nonit.isSelected())
            {
                JOptionPane.showMessageDialog(null,g+5);
            }
        }
    });
    
       

    }




    public static void main(String[]args)
    {
        qustion2 f=new qustion2();
        f.setLayout(new FlowLayout());
          f.setSize(300,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
    }
    
}
