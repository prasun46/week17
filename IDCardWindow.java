package Week17;
import javax.swing.*;

/**
 * Write a description of class LoginWindow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class IDCardWindow extends JFrame
{
    public IDCardWindow(Student student)
    {
        JLabel label = new JLabel(student.htmlString(), JLabel.CENTER);
        add(label);

        setTitle("Student ID Card Preview");
        setSize(450, 300);
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }
}

