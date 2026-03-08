package Week17;
import javax.swing.*;
import java.awt.*;

/**
 * Write a description of class Q1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class LibraryNotice extends JFrame 
{
    public LibraryNotice()
    {
       setTitle("Library Notice");
      setSize(400,300);
      
      JPanel panel= new JPanel();
      panel.setBounds(50,50,300,250);
      //panel.setBackground(Color.BLUE);
      panel.setBorder(BorderFactory.createTitledBorder("User Details"));
      
      JLabel label= new JLabel("Library Opens at 7:00 AM");
    
      label.setBounds(50,50,200,200); 
      
      JTextField txtField= new JTextField();
      txtField.setBounds(130,50,100,30);
      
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
        LibraryNotice ln=new LibraryNotice();
        ln.setVisible(true);
        
    }
    }
