import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
public class Menu extends JFrame implements ActionListener,ItemListener{
   JMenuBar bar =new JMenuBar();
    JMenu file=new JMenu("File"),
        format=new JMenu("Format"),
        color=new JMenu("Color"),
        font=new JMenu("Font");
    JMenuItem about=new JMenuItem("About"),exit=new JMenuItem("Exit");

    String colors[]={"Black","Blue","Red","Green"};
    Color cvalue[]={Color.black,Color.blue,Color.red,Color.green};
    String style[]={"Bold","Italic"};

    JRadioButtonMenuItem coloritem[]=new JRadioButtonMenuItem[colors.length];
    JCheckBoxMenuItem styleitem[]=new JCheckBoxMenuItem[style.length];


    JLabel display=new JLabel("Sample Text");

    ButtonGroup g= new ButtonGroup() ;
    public void actionPerformed(ActionEvent e)
    {
        for(int i=0;i<colors.length;i++)
        {
            if(coloritem[i].isSelected())
            {
                display.setForeground(cvalue[i]);
            }
            
        }
        repaint();
    }


    public void itemStateChanged(ItemEvent e)
    {
        if(styleitem[0].isSelected())
        {
            display.setFont(new Font(display.getFont().getName(),Font.BOLD,20));
            
        }
        if(styleitem[1].isSelected())
        {
            display.setFont(new Font(display.getFont().getName(),Font.ITALIC,20));

        }
        if(styleitem[0].isSelected()&&styleitem[1].isSelected())
        {
            display.setFont(new Font(display.getFont().getName(),Font.ITALIC+Font.BOLD,20));

        }
        repaint();
    }

    Menu()
    {
        super("Using JMenu");
        setJMenuBar(bar);
        file.setMnemonic('F');
        format.setMnemonic('r');
        color.setMnemonic('C');
        font.setMnemonic('n');
       about.setMnemonic('A');
        exit.setMnemonic('X');

        bar.add(file);
        bar.add(format);

        file.add(about);
       file.add(exit);

       format.add(color);
       format.add(font);
        for(int i=0;i<colors.length;i++)
        {
            coloritem[i]=new JRadioButtonMenuItem(colors[i]);
            color.add(coloritem[i]);
            g.add(coloritem[i]);
            coloritem[i].addActionListener(this);

        }
        for(int i=0;i<style.length;i++)
        {
            styleitem[i]=new JCheckBoxMenuItem(style[i]);
            font.add(styleitem[i]);
            styleitem[i].addItemListener(this);

        }
        add(display);

        about.addActionListener(new ActionListener()
    {
        public void actionPerformed(ActionEvent e)
    {
        JOptionPane.showMessageDialog(Menu.this,"Example using menus");
    }
    });
       exit.addActionListener(new ActionListener()
    {
        public void actionPerformed(ActionEvent e)
    {
        System.exit(0);
    }
    });
       



    }


    public static void main(String[]args)
    {
        Menu m=new Menu();
        m.setSize(300,600);
        m.setVisible(true);
    }
    
}
