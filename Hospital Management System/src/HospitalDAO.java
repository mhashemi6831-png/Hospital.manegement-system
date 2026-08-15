import java.util.ArrayList;


public class HospitalDAO {

	public void loadDepartments(Hospital hospital) {
	    DepartmentDAO departmentDAO = new DepartmentDAO();
	    ArrayList<Department> departments = departmentDAO.getAllDepartments();
	    hospital.setDepartments(departments);

	    for(int i=0; i<departments.size(); i++) {
	        Department a = departments.get(i);
	        departmentDAO.loadDoctors(a);
	        departmentDAO.loadPatients(a);

	        if(a.getDepartmentName().equals("Emergency")) {
	            hospital.setEmergency(a);
	        }
	        if(a.getDepartmentName().equals("In Patient Ward")) {
	            hospital.setInPatientWard(a);
	        }

	        if(a.getDepartmentName().equals("SpacialtyClinic")) {
	            hospital.setSpacialtyClinic(a);
	        }
	    }
	}
	public void loadAppointments(Hospital hospital) {
		AppointmentDAO appointmentDAO= new AppointmentDAO();
		ArrayList<Appointment> appointments= appointmentDAO.getAllAppointments();
		hospital.setAppointments(appointments);
	}
	public void loadShifts(Hospital hospital) {
		ShiftDAO shiftDAO= new ShiftDAO();
		ArrayList<Shift> shifts= shiftDAO.getAllShifts();
		hospital.setShifts(shifts);
	}
	public void loadBiliingSystem(Hospital hospital) {
		BillingSystemDAO billingSystemDAO= new BillingSystemDAO();
		billingSystemDAO.loadBillingSystem(hospital.getBillingSystem());
		
	}
	
}
