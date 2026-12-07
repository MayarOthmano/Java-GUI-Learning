package GraphicsJava2D;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class choosecolor extends JFrame implements ActionListener{
    JPanel panelcolor=new JPanel();
    JButton change=new JButton("Change Color");
    Color color;

    public void actionPerformed(ActionEvent e)
    {
        color=JColorChooser.showDialog(panelcolor,"choose a color",Color.WHITE);
        
        if(color==null)
        panelcolor.setBackground(Color.BLACK);
        else
            panelcolor.setBackground(color);
    }
     choosecolor()
     {
        super("Using JColorChooser");

        add(panelcolor,BorderLayout.CENTER);
        add(change,BorderLayout.SOUTH);
        change.addActionListener(this);

     }

    public static void main(String []args){
        choosecolor frame=new  choosecolor();
        frame.setSize(400,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(3);
    }
        
}
