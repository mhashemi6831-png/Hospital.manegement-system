import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
	
	private int appointmentid;
	private static int nextid=1;
	private Patient patient;
	private Doctor doctor;
	private String appointmentStatus;
	private LocalDate appointmentDate;
	private LocalTime appointmentTime;
	private Department department;
	
	public Appointment (Patient patient, Doctor doctor,Department department,LocalDate appointmentDate,  LocalTime appointmentTime) {
		this.appointmentid = nextid++;
		this.patient=patient;
		this.doctor=doctor;
		this.department=department;
		this.appointmentDate=appointmentDate;
		this.appointmentTime=appointmentTime;
		this.appointmentStatus= "شده رزرو.";
	}
	
	public void setAppointmentStatus(String appointmentStatus) {
		this.appointmentStatus=appointmentStatus;
	}
	public void setAppointmentDate(LocalDate appointmentDate) {
		this.appointmentDate=appointmentDate;
	}
	public void setAppointmentTime(LocalTime appointmentTime) {
		this.appointmentTime=appointmentTime;
	}
	
	public Patient getPatient() {
		return patient;
	}
	public Doctor getDoctor() {
		return doctor;
	}
	public Department getDepartment() {
		return department;
	}
	public String getAppointmentStatus() {
		return appointmentStatus;
	}
	public LocalDate getAppointmentDate() {
		return appointmentDate;
	}
	public LocalTime getAppointmentTime() {
		return appointmentTime;
	}
	public int getAppointmentid() {
		return appointmentid;
	}
	
	
	public void showAppointmentInformation() {
		System.out.println("نوبت شماره:"+appointmentid);
		System.out.println("بیمار نام:"+patient.getName() );
		System.out.println("دکتر نام:"+doctor.getName());
		System.out.println("نوبت زمان:"+appointmentDate +","+appointmentTime);
		System.out.println("وضعیت:"+appointmentStatus);
	}
}
