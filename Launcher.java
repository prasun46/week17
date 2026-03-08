package Week17;
import javax.swing.SwingUtilities;


/**
 * Write a description of class b here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Launcher
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            Student s1=new Student(101,"Prasun Tuladhar","Computing");
            Student s2=new Student(102,"Riya Manandhar","Networking");
            
            new IDCardWindow(s1);
            new IDCardWindow(s2);
        });
    }
}