package Basic01_Association;

public class Teacher {

    String name;

    public Teacher(String name){
        this.name = name;
    }

    public void teach(Student student){
        System.out.println(name+ " is teacher of"+student.getName());
    }

}


