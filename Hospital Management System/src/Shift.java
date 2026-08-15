import java.time.LocalDate;
import java.time.LocalTime;

import javax.swing.JOptionPane;

public class Shift {

		
	
	private Doctor doctor;
	private LocalDate date;
	private String shiftName;
	private LocalTime startTime;
	private LocalTime endTime;
	private String shiftId;
	private static int nextId=1;
	
	
	public Shift (String shiftName,Doctor doctor,LocalDate date,LocalTime startTime,LocalTime endTime) {
		this.shiftId= "S" +String.format("%03d", nextId++);
		this.shiftName=shiftName;
		this.doctor=doctor;
		this.date=date;
		this.startTime=startTime;
		this.endTime=endTime;
	}
	
	
	public void setShiftId(String shiftId) {
		this.shiftId=shiftId;
	}
	public static void setNextId(int nextId) {
		Shift.nextId=nextId;
	}
	
	public String getShiftName() {
		return shiftName;
	}
	public Doctor getDoctor() {
		return doctor;
	}
	public LocalDate getDate() {
		return date;
	}
	public LocalTime getStartTime() {
		return startTime;
	}
	public LocalTime getEndTime() {
		return endTime;
	}
	public String getShiftId() {
		return shiftId;
	}
	public void showShiftInformation() {
		JOptionPane.showMessageDialog(null,"اطلاعات شیفت\n"+"شیفت: "+shiftName+"\n"+"دکتر: "+doctor.getName()+"\n"+"تاریخ: "+date+"\n"+"زمان شروع: "+startTime+"\n"+"زمان پایان: "+endTime);
	}
	
}
