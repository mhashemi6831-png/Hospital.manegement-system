import java.time.LocalDate;
import java.time.LocalTime;

import javax.swing.JOptionPane;

public class Appointment {
	
	private String appointmentId;
	private static int nextId=1;
	private Patient patient;
	private Doctor doctor;
	private String appointmentStatus;
	private LocalDate appointmentDate;
	private LocalTime appointmentTime;
	private Department department;
	
	public Appointment (Patient patient, Doctor doctor,Department department,LocalDate appointmentDate,  LocalTime appointmentTime) {
		this.appointmentId ="A" +String.format("%03d", nextId++);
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
	public void setAppointmentId(String appointmentId) {
		this.appointmentId= appointmentId;
	}
	public static void setNextId(int nextId) {
	    Appointment.nextId = nextId;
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
	public String getAppointmentId() {
		return appointmentId;
	}
	
	
	public void showAppointmentInformation() {
		JOptionPane.showMessageDialog(null,"اطلاعات نوبت\n"+"شماره نوبت: "+appointmentId+"\n"+"نام بیمار: "+patient.getName()+"\n"+"نام دکتر: "+doctor.getName()+"\n"+
				                       "زمان نوبت: "+appointmentDate+", "+appointmentTime+"\n"+"وضعیت: "+appointmentStatus);
	}
	
	
	
	
	
	
}
