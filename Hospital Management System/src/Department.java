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
		String doctorsList="";
		String patientsList="";
		
		for(int i=0;i<doctors.size();i++) {
			doctorsList+=doctors.get(i).getName()+"\n";
		}
		
		for(int i=0;i<patients.size();i++) {
			patientsList+=patients.get(i).getName()+"\n";
		}
		JOptionPane.showMessageDialog(null,"اطلاعات بخش\n"+"بخش: "+departmentName+"\n"+"ظرفیت: "+capacity+"\n"+"تعداد بیماران: "+currentPatients+"\n"+
			                        	"ظرفیت باقی‌مانده: "+availableCapacity+"\n"+"لیست دکترها:\n"+doctorsList+"لیست بیماران:\n"+patientsList);
	}
	public void showDepartmentDetails() {
		int availableCapacity= capacity - currentPatients;
		JOptionPane.showMessageDialog(null,"اطلاعات بخش\n"+"بخش: "+departmentName+"\n"+"ظرفیت: "+capacity+"\n"+"تعداد بیماران: "+currentPatients+"\n"+"ظرفیت باقی‌مانده: "+availableCapacity);
	}
	public void showDepartmentPatient() {
		String patientsList="";
		
		for(int i=0;i<patients.size();i++) {
			patientsList+=patients.get(i).getName()+"\n";
		}
		
		JOptionPane.showMessageDialog(null,"لیست بیماران:\n"+patientsList);
	}
	public void showDepartmentDoctor() {
		String doctorsList="";
		
		for(int i=0;i<doctors.size();i++) {
			doctorsList+=doctors.get(i).getName()+"\n";
		}
		
		JOptionPane.showMessageDialog(null,
				"لیست دکترها:\n"+doctorsList);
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
		for(int i=0; i<patients.size();i++) {
			if(patients.get(i).getPatientId().equals(patient.getPatientId())) {
				return true;
			}
		}
		return false;
	}
	public boolean hasDoctor(Doctor doctor) {
		return doctors.contains(doctor);
	}
	
	
	
}
