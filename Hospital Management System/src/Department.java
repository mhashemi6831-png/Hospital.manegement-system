import java.util.ArrayList;

public class Department {

	private String departmentName;
	private int capacity;
	private int currentPatients;
	private int budget;
	
	private ArrayList <Doctor> doctors;
	private ArrayList <Patient> patients;

	
	public Department (String departmentName,int capacity,int budget) {
		this.currentPatients=0;
		this.departmentName =departmentName;
		this.capacity=capacity;
		this.budget=budget;
		this.doctors=new ArrayList<> ();
		this.patients=new ArrayList<> ();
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
		return new ArrayList<> (doctors);
	}
	public ArrayList<Patient> getPatientsList(){
		return new ArrayList<> (patients);
	}
	
	public void showDepartmentInformation() {
		int availableCapacity= capacity - currentPatients;
		System.out.println("بخش:"+departmentName);
		System.out.println("ظرفیت:"+capacity);
		System.out.println("بیماران تعداد:"+currentPatients );
		System.out.println("مانده باقی ظرفیت:"+availableCapacity);
		System.out.println("ها دکتر لیست:");
		for (int i=0;i<doctors.size();i++) {
			System.out.println(doctors.get(i).getName());
		}
		System.out.println("ها بیمار لیست:");
		for (int i=0;i<patients.size();i++) {
			System.out.println(patients.get(i).getName());
		}
	}
	public void showDepartmentDetails() {
		int availableCapacity= capacity - currentPatients;
		System.out.println("بخش:"+departmentName);
		System.out.println("ظرفیت:"+capacity);
		System.out.println("بیماران تعداد:"+currentPatients );
		System.out.println("مانده باقی ظرفیت:"+availableCapacity);
	}
	public void showDepartmentPatient() {
		System.out.println("بیماران لیست:");
		for (int i=0;i<patients.size();i++) {
			System.out.println(patients.get(i).getName());
		}
	}
	public void showDepartmentDoctor() {
		System.out.println("ها دکتر لیست:");
		for (int i=0;i<doctors.size();i++) {
			System.out.println(doctors.get(i).getName());
		}
	}	
	public void addDoctor(Doctor doctor) {
		doctors.add(doctor);
	}
	public void addPatient(Patient patient) {
		patients.add(patient);
		currentPatients++;
	}
	public void removeDoctor(Doctor doctor) {
		if(hasDoctor(doctor)) {
			doctors.remove(doctor);
		}else {
			System.out.println("دکتر موردنظر در این بخش نیست.");
		}
		
	}
	public void removePatient(Patient patient) {
		if (hasPatient(patient)) {
			patients.remove(patient);
			currentPatients--;
		}else {
			System.out.println("بیمار موردنظر در این بخش نیست.");
		}
		
	}
	public void addBudget(int amount) {
		budget+=amount;
	}
	public boolean hasPatient(Patient patient) {
		return patients.contains(patient);
	}
	public boolean hasDoctor(Doctor doctor) {
		return doctors.contains(doctor);
	}
	
}
