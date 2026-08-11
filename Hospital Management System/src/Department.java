import java.util.ArrayList;

public class Department {

	private String departmentName;
	private int capacity;
	private int currentPatients;
	private int budget;
	
	private ArrayList <Doctor> doctors;
	private ArrayList <Patient> patients;

	public Department (String departmentName,int capacity,int budget) {
		this.departmentName =departmentName;
		this.capacity=capacity;
		this.budget=budget;
		this.doctors=new ArrayList<> ();
		this.patients=new ArrayList<> ();
	}
	
	public void setDepartmentName(String departmentName) {
		this. departmentName= departmentName;
	}
	public void setCapacity(int capacity) {
		this.capacity=capacity;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public int getCapacity() {
		return capacity;
	}
	public int getCurrentPatients() {
		return currentPatients;
	}
	public int getBudget() {
		return budget;
	}
	public ArrayList<Doctor> getDoctorsList(){
		return doctors;
	}
	public ArrayList<Patient> getPatientsList(){
		return patients;
	}
	
	public void showDepartmentInformation() {
		int availableCapacity= capacity - currentPatients;
		System.out.println("بخش:"+departmentName);
		System.out.println("ظرفیت:"+capacity);
		System.out.println("بیماران تعداد:"+currentPatients );
		System.out.println("مانده باقی ظرفیت:"+availableCapacity);
		System.out.println("ها دکتر لیست:");
		for (int i=0;i<doctors.size();i++) {
			System.out.println(doctors.get(i));
		}
		System.out.println("ها بیمار لیست:");
		for (int i=0;i<patients.size();i++) {
			System.out.println(patients.get(i));
		}
	}
	public void addDoctor(Doctor doctor) {
		doctors.add(doctor);
	}
	public void addPatient(Patient patient) {
		if (currentPatients<capacity) {
		patients.add(patient);
		currentPatients++;
		} else {
			System.out.println(".است نکمیل بخش این ظرفیت");
		}
	}
	public void removeDoctor(Doctor doctor) {
		doctors.remove(doctor);
	}
	public void removePatient(Patient patient) {
		if (patients.remove(patient)) {
			currentPatients--;
		}else {
			System.out.println("ندارد وجود بخش این در بیمار این.");
		}
		
	}
	public void addBudget(int amount) {
		budget+=amount;
	}
	
	
}
