import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class gridlayout extends JFrame implements ActionListener {
    JButton button[]={new JButton("1"),new JButton("2"),new JButton("3"),new JButton("4"),new JButton("5"),new JButton("6")};
    boolean toggle=true;
     public void actionPerformed(ActionEvent e)
        {
            if(toggle)
            {
                 setLayout(new GridLayout(3,2));
            }
            else
            {
                setLayout(new GridLayout(2,3));
            }
            toggle=!toggle;
            validate();
        }
    gridlayout()
    {
        
        super("grid layout");
        setLayout(new GridLayout(2,3));
       
        for(int i=0;i<button.length;i++)
        {
            add(button[i]);
            button[i].addActionListener(this);
        }
       

    }
    public static void main(String[]args)
     {
    
      gridlayout f=new gridlayout();
       
        f.setSize(300,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
     }
}
