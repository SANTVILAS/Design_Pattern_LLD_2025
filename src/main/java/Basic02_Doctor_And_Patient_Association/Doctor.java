package Basic02_Doctor_And_Patient_Association;

public class Doctor {

    private String name;
    private String specilization;

 //   Patient patient;

    public Doctor(String name, String specilization){
        this.name = name;
        this.specilization=specilization;
    }



    // Docter diagnosis krta hai kiska patient ka
   // Docter and Patient is having Association

    public  void diagnosis(Patient patient){

        System.out.println("Dr "+name+"is diagnossis "+patient.getName());
        System.out.println("Patient's symptoms: " + patient.getSymptoms());
    }


    public void prescribedMedicine(Patient patient,String medicine){

        System.out.println("Dr. " + name + " prescribed " + medicine + " to " + patient.getName());
        patient.takeMedicine(medicine);
    }


}
