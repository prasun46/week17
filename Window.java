package Week17;
import javax.swing.*;
import java.awt.*;


/**
 * Write a description of class Window here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Window extends JFrame
{
    public Window()
    {
      setTitle("CS4001NI Programming");
      setSize(500,500);
      
      JPanel panel= new JPanel();
      panel.setBounds(50,50,400,400);
      //panel.setBackground(Color.BLUE);
      panel.setBorder(BorderFactory.createTitledBorder("User Details"));
      
      JLabel label= new JLabel("Username:");
    
      label.setBounds(20,50,100,30);
      
      JTextField txtField= new JTextField();
      txtField.setBounds(130,50,100,30);
      
      JButton btn= new JButton("Submit");
      btn.setBounds(20,90,100,30);
      btn.setBackground(new Color(255,200,0));
      btn.setForeground(Color.RED);
      
      panel.add(btn);
      panel.add(label);
      panel.setLayout(null);
      setLayout(null);
      add(panel);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setLocationRelativeTo(null);
      setVisible(true);  
    }
    public static void main(String[] args)
    {
        Window wd=new Window();
        wd.setVisible(true);
        
    }
}