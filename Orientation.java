package Week17;
import javax.swing.*;
import java.awt.*;


/**
 * Write a description of class Orientation here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Orientation extends JFrame
{
    public Orientation()
    {
      setTitle("Event Announcement");
      setSize(500,500);
        
      JPanel panel= new JPanel();
      panel.setBounds(50,50,400,400);
      panel.setBackground(new Color(173,216,213));
      panel.setBorder(BorderFactory.createTitledBorder("College Event Announcement"));
      
      JLabel label= new JLabel("Welcome to Orientation Day");
    
      label.setBounds(50,50,100,100);
      
      JTextField txtField= new JTextField();
      txtField.setBounds(130,50,100,30);
      
      
      
      
      panel.add(label);
      panel.setLayout(null);
      setLayout(null);
      add(panel);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setLocationRelativeTo(null);
      setResizable(false);
      setVisible(true);  
    }
    public static void main(String[] args)
    {
        Orientation od=new Orientation();
        od.setVisible(true);
        
    }
        
        
    }
