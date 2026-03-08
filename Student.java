package Week17;



/**
 * Write a description of class a here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student 
{
    int studentId;
    String name, course;
    public Student(int id, String name, String course)
    {
        this.studentId = id;
        this.name = name;
        this.course = course;
    }
    public String htmlString()
    {
        return String.format(
            "<html><body><p>%s</p><br><p>%s</p><br><p>%s</p></body></html>",
            studentId, name, course
        );
    }
}