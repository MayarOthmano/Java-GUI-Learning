import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class borderlayout extends JFrame implements ActionListener {
    String name[]={"Hid North","Hid South","Hid East","Hid Center","Hid West"};

    JButton button[]=new JButton [name.length];
    
        public void actionPerformed(ActionEvent e)
        {
            for(JButton buttons:button)
            {
            if(e.getSource()==buttons)
            {
              buttons .setVisible(false);
            }
            else{
                buttons.setVisible(true);
            }
        }
        }
    




    borderlayout(){
    super("border layout");
    
    for(int i=0;i<name.length;i++)
    {
        button[i]=new JButton(name[i]);
        button[i].addActionListener(this);
    }

    add(button[0],BorderLayout.NORTH);
    add(button[1],BorderLayout.SOUTH);
    add(button[2],BorderLayout.EAST);
    add(button[3],BorderLayout.WEST);
    add(button[4],BorderLayout.CENTER);

}


     public static void main(String[]args)
     {
    
      borderlayout f=new borderlayout();
       
        f.setSize(300,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
     }
    }
    
    

