package Basic01_Association;

public class AssociationTest {

    public static void main(String[] args) {

        Teacher teacher = new Teacher("Gokul");
        Student student = new Student("Santvilas");


        teacher.teach(student);

    }
}
