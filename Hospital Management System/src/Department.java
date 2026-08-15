import java.util.ArrayList;

import javax.swing.JOptionPane;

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
		JOptionPane.showMessageDialog(null,"بخش:"+departmentName);
		JOptionPane.showMessageDialog(null,"ظرفیت:"+capacity);
		JOptionPane.showMessageDialog(null,"بیماران تعداد:"+currentPatients );
		JOptionPane.showMessageDialog(null,"مانده باقی ظرفیت:"+availableCapacity);
		JOptionPane.showMessageDialog(null,"ها دکتر لیست:");
		
		for (int i=0;i<doctors.size();i++) {
			JOptionPane.showMessageDialog(null,doctors.get(i).getName());
		}
		JOptionPane.showMessageDialog(null,"ها بیمار لیست:");
		
		for (int i=0;i<patients.size();i++) {
			JOptionPane.showMessageDialog(null,patients.get(i).getName());
		}
	}
	public void showDepartmentDetails() {
		int availableCapacity= capacity - currentPatients;
		JOptionPane.showMessageDialog(null,"بخش:"+departmentName);
		JOptionPane.showMessageDialog(null,"ظرفیت:"+capacity);
		JOptionPane.showMessageDialog(null,"بیماران تعداد:"+currentPatients );
		JOptionPane.showMessageDialog(null,"مانده باقی ظرفیت:"+availableCapacity);
	}
	public void showDepartmentPatient() {
		JOptionPane.showMessageDialog(null,"بیماران لیست:");
		for (int i=0;i<patients.size();i++) {
			JOptionPane.showMessageDialog(null,patients.get(i).getName());
		}
	}
	public void showDepartmentDoctor() {
		JOptionPane.showMessageDialog(null,"ها دکتر لیست:");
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
			JOptionPane.showMessageDialog(null,"دکتر موردنظر در این بخش نیست.");
		}
		
	}
	public void removePatient(Patient patient) {
		if (hasPatient(patient)) {
			patients.remove(patient);
			currentPatients--;
		}else {
			JOptionPane.showMessageDialog(null,"بیمار موردنظر در این بخش نیست.");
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
