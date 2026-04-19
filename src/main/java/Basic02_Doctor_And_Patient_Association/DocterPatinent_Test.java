package Basic02_Doctor_And_Patient_Association;

public class DocterPatinent_Test {


    public static void main(String[] args) {
        System.out.println("=== Doctor-Patient Example ===");
        Doctor doctor = new Doctor("Smith", "Cardiologist");
        Patient patient = new Patient("John", "Chest pain");
        System.out.println(doctor);
        doctor.diagnosis(patient);
        doctor.prescribedMedicine(patient,"Aspirin");


    }
            }
