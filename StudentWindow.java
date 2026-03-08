package Week17;
import javax.swing.*;
import java.awt.*;


/**
 * Write a description of class StudentWindow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StudentWindow extends JFrame
{
    public StudentWindow()
    {
    setTitle("Student Profile");
    setSize(500,500);
    
    JPanel panel= new JPanel();
    panel.setBounds(50,50,400,400);
      
      panel.setBorder(BorderFactory.createTitledBorder("Student Profile"));
      
      JLabel label= new JLabel("Welcome to Student Profile");
    
      label.setBounds(50,50,400,150);
      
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
    SwingUtilities.invokeLater(()->{
    
        StudentWindow sw=new StudentWindow();
        sw.setVisible(true);   
    });
    
}
}