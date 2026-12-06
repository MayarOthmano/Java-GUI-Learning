import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class panel extends JFrame {
    JButton button[]=new JButton[5];
    JPanel buttonpanel=new JPanel();

    panel()
    {
        super("using JPanel");
        buttonpanel.setLayout(new GridLayout(1,button.length));
        for(int i=0;i<button.length;i++)
        {
            button[i]=new JButton("Button"+i);
            buttonpanel.add(button[i]);

            
        }
        add(buttonpanel,BorderLayout.SOUTH);


    }
    public static void main(String[]args)
     {
    
      panel f=new panel();
       
        f.setSize(300,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(3);
     }
}
