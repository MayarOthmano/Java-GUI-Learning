import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class qustioninmidexam extends JFrame {
    
    
    JLabel l=new JLabel();
    JButton b=new JButton("Click here");
    JPanel p=new JPanel();
     FlowLayout fl=new FlowLayout();
     int count=0;
     

    qustioninmidexam()
    {
        super("MID Exam");
       
        fl.setAlignment(FlowLayout.CENTER);
        p.setLayout(fl);
        p.add(l);
        add(p,BorderLayout.CENTER);

        add(b,BorderLayout.SOUTH);
        b.addMouseListener(new MouseAdapter()
    {
        public void mouseClicked(MouseEvent e)
        {
            
            
            if(e.getClickCount()==1)
            {
               count++;
                l.setText(""+count);
                
            }
             else if(e.getClickCount()==2)
            {
              count=0;
                l.setText(""+count);
                
            }
    }

        
        });

    }
    public static void main(String args[])
    {
        qustioninmidexam f=new qustioninmidexam();
         
        f.setSize(300,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
    }
}
