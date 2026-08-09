import java.util.ArrayList;

public class Hospital {
	
	private  ArrayList<Department> departments;
	
	Department emergency = new Department ("Emergency", 50);
	Department clinic = new Department ("Clinic",80);
	Department spacialtyClinic = new Department ("SpacialtyClinic",50 );
	Department inPatientWard = new Department ("InPatientWard", 100);
	
	
	public Hospital() {
		this.departments= new ArrayList<>();
	}
	
	
	public ArrayList<Department> getDepartments(){
		return departments;
	}
	
	public void addDepartment(Department department) {
		departments.add(department);
	}
	public void removeDeprtmenyts(Department department) {
		departments.remove(department);
	}
	
}
