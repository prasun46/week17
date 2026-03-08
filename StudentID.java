package Week17;
import javax.swing.*;
import java.awt.*;


/**
 * Write a description of class StudentID here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StudentID extends JFrame
{
    public StudentID()
    {
    setTitle("Student ID Preview");
    setSize(500,500);
    
    JPanel panel= new JPanel();
    panel.setBounds(50,50,400,400);
    //panel.setBackground(Color.BLUE);
    panel.setBorder(BorderFactory.createTitledBorder("StudentID"));
      
    String htmlText="<html><body><div><p>Name:Shishir Mishra</p><p>Module:Programming</p><p>College:Islington College</p></div></body></html>";
      
    JLabel label= new JLabel(htmlText, SwingConstants.CENTER);
    
    label.setBounds(20,20,300,300);
      
      
      
      
     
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
        StudentID id=new StudentID();
        id.setVisible(true);
        
    }
}