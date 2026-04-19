package Basic02_Doctor_And_Patient_Association;

public class Patient {

    private String name;
    private String symptoms;

    public Patient(String name, String symptoms){
     this.name = name;
     this.symptoms=symptoms;
    }


    public void takeMedicine(String medicine){

        System.out.println(name+" taking medicine "+medicine);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }
}
