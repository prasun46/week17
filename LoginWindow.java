package Week17;
import javax.swing.*;
import java.awt.*;


/**
 * Write a description of class LoginWindow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class LoginWindow extends JFrame
{
    public LoginWindow()
    {
        setTitle("Login Window");
        setSize(500,500);
        
      JPanel panel= new JPanel();
      panel.setBounds(50,50,400,400);
      //panel.setBackground(Color.BLUE);
      panel.setBorder(BorderFactory.createTitledBorder("Login Screen"));
      
      JLabel label= new JLabel("Username:");
    
      label.setBounds(20,50,100,30);
      
      JTextField txtField= new JTextField();
      txtField.setBounds(130,50,100,30);
      
      JButton btn= new JButton("LOGIN");
      btn.setBounds(20,90,150,30);
      btn.setBackground(new Color(255,200,0));
      btn.setForeground(Color.GREEN);
      
      panel.add(btn);
      panel.add(label);
      panel.add(txtField);
      panel.setLayout(null);
      setLayout(null);
      add(panel);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setLocationRelativeTo(null);
      setVisible(true);  
    }
    public static void main(String[] args)
    {
        LoginWindow lw=new LoginWindow();
        lw.setVisible(true);
        
    }
}