import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class flowlayout extends JFrame{
    JButton right =new JButton("Right");
    JButton center =new JButton("Center");
    JButton left =new JButton("Left");

    JLabel setting =new JLabel("Setting");
    JLabel message =new JLabel("Message");
    JLabel profile =new JLabel("Profile");
    JLabel home =new JLabel("Home");

    Container contaner=getContentPane();
    
    FlowLayout layout=new FlowLayout();
    private class ActionHandler implements ActionListener{
        public void actionPerformed(ActionEvent e)
        {
            if(e.getSource()==right)
            {
                layout.setAlignment(FlowLayout.RIGHT);
                layout.layoutContainer(contaner);
               
            }
            if(e.getSource()==center)
            {
                layout.setAlignment(FlowLayout.CENTER);
                layout.layoutContainer(contaner);
            }
            if(e.getSource()==left)
            {
               layout.setAlignment(FlowLayout.LEFT);
               layout.layoutContainer(contaner);
            }
        }
    }

    flowlayout()
    {
        
        super("Customize Toolbar");
        setLayout(layout);
        add(right);
       add(center);
       add(left);

      add(setting);
      add(message);
      add(profile);
      add(home);

      
       right.addActionListener(new ActionHandler());
       left.addActionListener(new ActionHandler());
       center.addActionListener(new ActionHandler());



       

    }
    public static void main(String[]args)
    {
        flowlayout f=new flowlayout();
        f.setSize(400,400);
        f.setVisible(true);
    }
    
}
