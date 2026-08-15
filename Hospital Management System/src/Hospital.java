import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class Hospital {
	
	private  ArrayList<Department> departments;
	private ArrayList<Appointment> appointments;
	private Department emergency;
	private Department inPatientWard;
	private Department spacialtyClinic;
	private BillingSystem billingSystem;
	private ArrayList<Shift> shifts;
	private Shift morning;
	private Shift evening;
	private Shift night;
	
	
	public Hospital() {
		
			this.departments= new ArrayList<>();
			this.appointments= new ArrayList<>();
			this.billingSystem=new BillingSystem();
			this.billingSystem.laodBills();
			this.shifts=new ArrayList<>();
			this.morning=new Shift("صبح",null,null,LocalTime.of(8, 00),LocalTime.of(16, 00));
			this.evening=new Shift("عصر",null,null,LocalTime.of(16, 00),LocalTime.of(00, 00));
			this.night=new Shift("شب",null,null,LocalTime.of(00, 00),LocalTime.of(8, 00));
			
			HospitalDAO hospitalDAO= new HospitalDAO();
			hospitalDAO.loadDepartments(this);
			hospitalDAO.loadAppointments(this);
			hospitalDAO.loadBiliingSystem(this);
			hospitalDAO.loadShifts(this);
			
			
			
		}
	
	
	public void setDepartments(ArrayList<Department> departments) {
		this.departments=departments;
	}
	public void setAppointments( ArrayList<Appointment> appointments) {
		this.appointments=appointments;
	}
	public void setShifts(ArrayList<Shift> shifts) {
		this.shifts=shifts;
	}
	public void setEmergency( Department emergency) {
		this.emergency= emergency;
	}
	public void setInPatientWard(Department inPatientWard) {
		this.inPatientWard= inPatientWard;
	}
	public void setSpacialtyClinic(Department spacialtyClinic) {
		this.spacialtyClinic= spacialtyClinic;
	}
	
	public Department getSpacialtyClinic() {
		    return spacialtyClinic;
		}
	public Department getInPatientWard() {
		    return inPatientWard;
		}
	public Department getEmergency() {
		    return emergency;
		}	
	public ArrayList<Department> getDepartments(){
		return departments;
	}
	public ArrayList<Appointment> getAppoinments(){
		return appointments;
	}
	public BillingSystem getBillingSystem() {
		return billingSystem;
	}
	public Shift getMorning() {
		return morning;
	}
	public Shift getEvening() {
		return evening;
	}
	public Shift getNight() {
		return night;
	}
	
	
	
 	public void addDepartment(Department department) { 
		departments.add(department);
	}
 	public void admit (Patient patient, Doctor doctor) {
 		
 		if(inPatientWard.getCurrentPatients()== inPatientWard.getCapacity()) {
 			JOptionPane.showMessageDialog(null,"ظرفیت بخش تکمیل است.");
 			return;
 		}
 		
 		if(countDocPatients(doctor)==2) {
 			JOptionPane.showMessageDialog(null,".است تکمیل موردنظر پزشک بیماران ظرفیت");
 			return;
 		}
 		
 		if(inPatientWard.hasPatient(patient)) {
 			JOptionPane.showMessageDialog(null,"بیمار قبلا در بخش ثبت شده است.");
 			return;
 		}
 		
 		Appointment appointment= new Appointment(patient,doctor,inPatientWard,LocalDate.now(), LocalTime.now());
 		appointment.setAppointmentStatus("شد پذیرش.");
 		AppointmentDAO appointmentDAO3= new AppointmentDAO();
 		appointmentDAO3.addAppointment(appointment);
 		appointments.add(appointment);
 		inPatientWard.addPatient(patient);
 		DepartmentDAO departmentDAO3= new DepartmentDAO();
 		departmentDAO3.addPatient(inPatientWard, patient);
 		billingSystem.createBill(patient,inPatientWard);
 	}
	public void emergency(Patient patient, Doctor doctor) {
 		Appointment appointment;
 		AppointmentDAO appointmentDAO3= new AppointmentDAO();
 		DepartmentDAO departmentDAO3= new DepartmentDAO();
 		
 		if(emergency.getCurrentPatients()<emergency.getCapacity()) {
 			
 			if(!checkDocShift(doctor,LocalDate.now(),LocalTime.now())) {
 				JOptionPane.showMessageDialog(null,"ندارد حضور اورژانس در موردنظر دکتر.");
 	 			return;
 			}
 			
 			if(countDocEmPatients(doctor)==2) {
 	 			JOptionPane.showMessageDialog(null,".است تکمیل موردنظر پزشک بیماران ظرفیت");
 	 			return;
 	 		}
 			
 			appointment= new Appointment(patient, doctor,emergency, LocalDate.now(), LocalTime.now());
 			appointment.setAppointmentStatus("اورژانسی");
 			appointmentDAO3.addAppointment(appointment);
 			appointments.add(appointment);
 			emergency.addPatient(patient);
 	 		departmentDAO3.addPatient(emergency, patient);
 	 		billingSystem.createBill(patient, emergency);
 	 		return;
 		}else {
 			JOptionPane.showMessageDialog(null,".شود می منتقل دیگر بخش به بیمار است نکمیل اورژانس ؛ظرفیت" );
 		}
 		
 		if(inPatientWard.getCurrentPatients()<inPatientWard.getCapacity()) {
 			
 			if(countDocPatients(doctor)==2) {
 				JOptionPane.showMessageDialog(null,".است تکمیل موردنظر پزشک بیماران ظرفیت");
 	 			return;
 	 		}
 			
 			appointment= new Appointment(patient, doctor,inPatientWard, LocalDate.now(), LocalTime.now());
 			appointment.setAppointmentStatus("اورژانسی");
 			appointmentDAO3.addAppointment(appointment);
 			appointments.add(appointment);
 			inPatientWard.addPatient(patient);
 	 		departmentDAO3.addPatient(inPatientWard, patient);
 			billingSystem.createBill(patient, inPatientWard);
 			return;
 		}
 		
 		JOptionPane.showInternalMessageDialog(null,"هشدار وضعیت بحرانی: ظرفیت بخش ها تکمیل است و بیمار اورژانسی جدید وارد شد.");
 		appointment= new Appointment(patient, doctor,emergency, LocalDate.now(), LocalTime.now());
 		appointment.setAppointmentStatus(" خازج از ظرفیت اورژانسی");
 		appointmentDAO3.addAppointment(appointment);
 		appointments.add(appointment);
 		emergency.addPatient(patient);
 		departmentDAO3.addPatient(emergency, patient);
 		billingSystem.createBill(patient, emergency);
 	}
	public void disCharge(Patient patient,Department department) {
 		
 	    if(department.getCurrentPatients()==0) {
 	        JOptionPane.showMessageDialog(null,"!است خالی بخش");
 	        return;
 	    }
 	    
 	    DepartmentDAO departmentDAO3= new DepartmentDAO();
 	    AppointmentDAO appointmentDAO3= new AppointmentDAO();
 	    
 	    if(!department.hasPatient(patient)) {
 	        JOptionPane.showMessageDialog(null,"بیمار موردنظر در این بخش نیست.");
 	        return;
 	    }
 	    department.removePatient(patient);
 	    departmentDAO3.removePatient(department,patient);
 	    
 	    for(int i=0; i<appointments.size();i++) {
 	        Appointment a=appointments.get(i);
 	        
 	        if(a.getPatient()== patient && a.getDepartment()== department) {
 	            a.setAppointmentStatus(".شد ترخیص");
 	            appointmentDAO3.updateAppointmentStatus(a);
 	        }
 	    }
 	    
 	    if(department.getCurrentPatients()==0) {
 	        JOptionPane.showMessageDialog(null,"شد تخلیه کامل طور به بخش.");
 	        billingSystem.addDepartmentReward(department);
 	    }
 	}
	public void visit(Patient patient, Doctor doctor, LocalDate date, LocalTime time) {
 		
 		if(date.isBefore(LocalDate.now())) {
 			JOptionPane.showMessageDialog(null,"است نامعتبر شده وارد تاریخ.");
 			return;
 		}
 		
 		if(LocalDate.now().equals(date) && time.isBefore(LocalTime.now())) {
 			JOptionPane.showMessageDialog(null,"است نامعتبر شده وارد زمان.");
 			return;
 		}
 		
 		if( !((!time.isBefore(LocalTime.of(8, 0)) && time.isBefore(LocalTime.of(11, 30))) || (!time.isBefore(LocalTime.of(16, 0)) && time.isBefore(LocalTime.of(19, 30)))) ) {
 			JOptionPane.showMessageDialog(null,"است نامعتبر شده وارد زمان.");
 			return;
 		}
 		
 		if (countDepAppointments(spacialtyClinic,date)==6) {
 			JOptionPane.showMessageDialog(null,".است تکمیل روز این در کلینیک ظرفیت");
 			return;
 		}
 		
 		if(!checkDocShift(doctor,date,time)) {
 			JOptionPane.showMessageDialog(null,"ندارد حضور کلینیک در موردنظر زمان در دکنر.");
 			return;
 		}
 		
 		if(countDocAppointments(doctor,date)==2) {
 			JOptionPane.showMessageDialog(null,".است تکمیل روز این در موردنظر پزشک نوبت ظرفیت");
 			return;
 		}
 		
 		if(checkAppointmentTime(doctor,date,time)) {
 			JOptionPane.showMessageDialog(null,".است شده رزرو قبلا موردنظر پزشک برای ساعت این");
 			return;
 		}
 		
 		Appointment appointment= new Appointment(patient, doctor,spacialtyClinic, date, time);
 		AppointmentDAO appointmentDAO3= new AppointmentDAO();
 		appointmentDAO3.addAppointment(appointment);
 		appointments.add(appointment);
 		spacialtyClinic.addPatient(patient);
 		DepartmentDAO departmentDAO3= new DepartmentDAO();
 		departmentDAO3.addPatient(spacialtyClinic, patient);
 		billingSystem.createBill(patient, spacialtyClinic);
 	}
	public void completeVisit(String appointmentId) {
 		Appointment a= findAppointmentById(appointmentId);
 		
 		if(a== null) {
 			JOptionPane.showMessageDialog(null,"نیست موجود موردنظر نوبت.");
 			return;
 		}
 		
 		if(a.getAppointmentStatus().equals("ویزیت شد.")) {
 			JOptionPane.showMessageDialog(null,"این نوبت قبلا تکمیل شده است.");
 			return;
 		}
 		a.setAppointmentStatus(".شد ویزیت");
 		AppointmentDAO appointmentDAO3= new AppointmentDAO();
 		appointmentDAO3.updateAppointmentStatus(a);
 		a.getDepartment().removePatient(a.getPatient());
 		DepartmentDAO departmentDAO3= new DepartmentDAO();
 		departmentDAO3.removePatient(a.getDepartment(),a.getPatient());
 	}
	public void showDepartmentsName() {
		for(int i=0; i<departments.size(); i++) {
			JOptionPane.showMessageDialog(null,departments.get(i).getDepartmentName());
		}
	}
	public void showDepartmentsInformation() {
		for(int i=0; i<departments.size(); i++) {
			departments.get(i).showDepartmentInformation();
			JOptionPane.showMessageDialog(null,"---------------");
		}
	}
	public int countDocAppointments(Doctor doctor,LocalDate date) {
		int count=0;
		AppointmentDAO appointmentDAO3=new AppointmentDAO();
		ArrayList<Appointment> doctorAppointments3=appointmentDAO3.getAppointmentsByDoctor(doctor,date);
		
		for(int i=0; i<doctorAppointments3.size(); i++) {
			Appointment a=doctorAppointments3.get(i);
			
			if(!a.getAppointmentStatus().equals(".شد ویزیت")) {
				count++;
			}
		}
		return count;
	}
	public int countDepAppointments(Department department,LocalDate date) {
		int count=0;
		AppointmentDAO appointmentDAO3=new AppointmentDAO();
		ArrayList<Appointment> departmentAppointments3= appointmentDAO3.getAppointmentsByDepartment(department,date);
		
		for(int i=0;i<departmentAppointments3.size();i++) {
			Appointment a=departmentAppointments3.get(i);
			
			if(!a.getAppointmentStatus().equals(".شد ویزیت")) {
				count++;
			}
		}
		return count;
	}
	public boolean checkAppointmentTime(Doctor doctor,LocalDate date,LocalTime time) {
		AppointmentDAO appointmentDAO3=new AppointmentDAO();
		ArrayList<Appointment> doctorAppointments3=appointmentDAO3.getAppointmentsByDoctor(doctor,date);
		
		for(int i=0;i<doctorAppointments3.size();i++) {
			Appointment a=doctorAppointments3.get(i);
			
			if(a.getAppointmentTime().equals(time)) {
				return true;
			}
		}
		return false;
	}
	public int countDocPatients(Doctor doctor) {
		int count=0;
		AppointmentDAO appointmentDAO3= new AppointmentDAO();
		ArrayList<Appointment> doctorPatients3=appointmentDAO3.getAppointmentsByDoctorAndDepartment(doctor,inPatientWard);
		
		for(int i=0; i<doctorPatients3.size(); i++) {
			Appointment a=doctorPatients3.get(i);
			
			if(!a.getAppointmentStatus().equals(".شد ترخیص")) {
				count++;
			}
		}
		return count;
	}
	public int countDocEmPatients(Doctor doctor) {
		int count=0;
		AppointmentDAO appointmentDAO3=new AppointmentDAO();
		ArrayList<Appointment> doctorPatients3=appointmentDAO3.getAppointmentsByDoctorAndDepartment(doctor,emergency);
		
		for(int i=0;i<doctorPatients3.size();i++) {
			Appointment a=doctorPatients3.get(i);
			
			if(!a.getAppointmentStatus().equals(".شد ترخیص")) {
				count++;
			}
		}
		return count;
	}
	public void setDocShift(Doctor doctor, LocalDate date, Shift selectedShift) {
		
		if(selectedShift != morning && selectedShift != evening && selectedShift != night) {
			JOptionPane.showMessageDialog(null,"است معتبر نا شده انتخاب شیفت.");
			return;
		}
		
		int count=0;
		
		for(int i=0; i<shifts.size(); i++ ) {
			Shift a=shifts.get(i);
			
			if(a.getDoctor()==doctor && a.getDate().equals(date)) {
				count++;
			}
		}
		
		if(count==2) {
			JOptionPane.showMessageDialog(null,"نیست مجاز دکتر برای شیفت انتخاب.");
			return;
			}
		
		int count2=0;
		for(int i=0; i<shifts.size(); i++ ) {
			Shift a=shifts.get(i);
			
			if(a.getShiftName().equals(selectedShift.getShiftName()) && a.getDate().equals(date) && spacialtyClinic.getDoctorsList().contains(a.getDoctor()) && spacialtyClinic.getDoctorsList().contains(doctor)) {
				count2++;
			}
		}
		if(count2==3) {
			JOptionPane.showMessageDialog(null,"ظرفیت این شیفت تکمیل است.");
			return;
		}
		
		int count3=0;
		for(int i=0; i<shifts.size(); i++ ) {
			Shift a=shifts.get(i);
			
			if(a.getShiftName().equals(selectedShift.getShiftName()) && a.getDate().equals(date) && emergency.getDoctorsList().contains(a.getDoctor()) && emergency.getDoctorsList().contains(doctor)) {
				count3++;
			}
			
		}
		
		if(count3==3) {
			JOptionPane.showMessageDialog(null,"ظرفیت این شیفت تکمیل است.");
			return;
		}
		
		if(spacialtyClinic.getDoctorsList().contains(doctor) && selectedShift==night) {
			JOptionPane.showMessageDialog(null,"شیفت برای دکتر موردنظر معتبر نمی باشد.");
			return;
		}
			
		Shift shift=new Shift(selectedShift.getShiftName(),doctor,date,selectedShift.getStartTime(),selectedShift.getEndTime());
		ShiftDAO shiftDAO=new ShiftDAO();
		shiftDAO.addShift(shift);
		shifts.add(shift);
		JOptionPane.showMessageDialog(null,"شیفت با موفقیت ثبت شد.");
	}
	public boolean checkDocShift(Doctor doctor, LocalDate date, LocalTime time) {

		ShiftDAO shiftDAO=new ShiftDAO();
		ArrayList<Shift> shifts=shiftDAO.getShiftsByDate(date);

		for(int i=0;i<shifts.size();i++) {

			Shift a=shifts.get(i);
			if(a.getDoctor().getId().equals(doctor.getId()) && a.getDate().equals(date)) {
				
				
				if(a.getEndTime().equals(LocalTime.of(0,0))) {
					if(!time.isBefore(a.getStartTime())) {
						return true;
					}

				}else {

					if(time.isBefore(a.getEndTime())
							&& !time.isBefore(a.getStartTime())) {
						return true;
					}
				}
			}
		}

		return false;
	}
	public void showWaitingAppointments() {
		LocalDate today=LocalDate.now();
		LocalTime now=LocalTime.now();
		AppointmentDAO appointmentDAO=new AppointmentDAO();
		ArrayList<Appointment> appointments=appointmentDAO.getAllAppointments();
		boolean b=false;
		
		for(int i=0;i<appointments.size();i++) {
			Appointment a=appointments.get(i);
			
			if(a.getDepartment().getDepartmentName().equals(spacialtyClinic.getDepartmentName()) && ((a.getAppointmentDate().equals(today) && !a.getAppointmentTime().isBefore(now)) || a.getAppointmentDate().isAfter(today))) {
				a.showAppointmentInformation();
				JOptionPane.showMessageDialog(null,"------------------");
				b=true;
			}
		}
		
		if(!b) {
			JOptionPane.showMessageDialog(null,"لیست انتظار خالی است.");
		}
	}
	public void addAppointment(Appointment appointment) {
		appointments.add(appointment);
	}
	public Appointment findAppointmentById(String appointmentId) {
		AppointmentDAO appointmentDAO=new AppointmentDAO();
		return appointmentDAO.findAppointmentById(appointmentId);
	}
	public void showAllPatients() {
		JOptionPane.showMessageDialog(null,"بخش اورژانس:");
		JOptionPane.showMessageDialog(null,emergency.getPatientsList());
		JOptionPane.showMessageDialog(null,"-----------------");
		JOptionPane.showMessageDialog(null,"بخش بستری:");
		JOptionPane.showMessageDialog(null,inPatientWard.getPatientsList());
		JOptionPane.showMessageDialog(null,"-----------------");
		JOptionPane.showMessageDialog(null,"کلینیک:");
		JOptionPane.showMessageDialog(null,spacialtyClinic.getPatientsList());
	}
	public void showAllDoctors() {
		JOptionPane.showMessageDialog(null,"بخش اورژانس:");
		JOptionPane.showMessageDialog(null,emergency.getDoctorsList());
		JOptionPane.showMessageDialog(null,"-----------------");
		JOptionPane.showMessageDialog(null,"بخش بستری:");
		JOptionPane.showMessageDialog(null,inPatientWard.getDoctorsList());
		JOptionPane.showMessageDialog(null,"-----------------");
		JOptionPane.showMessageDialog(null,"کلینیک:");
		JOptionPane.showMessageDialog(null,spacialtyClinic.getDoctorsList());
	}
	public void showTodayAdmissions() {
		LocalDate today=LocalDate.now();
		AppointmentDAO appointmentDAO= new AppointmentDAO();
		ArrayList<Appointment> appointments3= appointmentDAO.getAppointmentsByDate(today);
		
		for(int i=0; i<appointments3.size(); i++) {
			Appointment a=appointments3.get(i);
			
			if(a.getDepartment().getDepartmentName().equals(emergency.getDepartmentName())) {
				JOptionPane.showMessageDialog(null,"اورژانس");
				a.showAppointmentInformation();
				JOptionPane.showMessageDialog(null,"-------------");
			}
			
			if(a.getDepartment().getDepartmentName().equals(inPatientWard.getDepartmentName())) {
				JOptionPane.showMessageDialog(null,"بستری:");
				a.showAppointmentInformation();
			}
		}
	}
	public void showTodayDoctorAppointment(Doctor doctor) {
		LocalDate today=LocalDate.now();
		AppointmentDAO appointmentDAO=new AppointmentDAO();
		ArrayList<Appointment> doctorAppointments=appointmentDAO.getAppointmentsByDoctor(doctor,today);
		
		if(doctorAppointments.size()==0) {
			JOptionPane.showMessageDialog(null,"امروز نوبتی برای دکتر مورد نظر ثبت نشده.");
		}
		
		for(int i=0; i<doctorAppointments.size();i++) {
			Appointment a=doctorAppointments.get(i);
			a.showAppointmentInformation();
			JOptionPane.showMessageDialog(null,"----------------");
		}
	}
	public void showShiftsByDate(LocalDate date) {
		ShiftDAO shiftDAO= new ShiftDAO();
		ArrayList<Shift> shifts3=shiftDAO.getShiftsByDate(date);
		
		for(int i=0; i<shifts3.size(); i++) {
			Shift a=shifts3.get(i);
			
			if(emergency.getDoctorsList().contains(a.getDoctor())) {
				JOptionPane.showMessageDialog(null,"اورژانس بخش");
				a.showShiftInformation();
				JOptionPane.showMessageDialog(null,".................");
			}
			
			if(spacialtyClinic.getDoctorsList().contains(a.getDoctor())) {
				JOptionPane.showMessageDialog(null,"بخش و کلینیک");
				a.showShiftInformation();
				JOptionPane.showMessageDialog(null,".................");
			}
		}
	}
	public void showTodayAppointments() {
		LocalDate today=LocalDate.now();
		AppointmentDAO a=new AppointmentDAO();
		ArrayList<Appointment> appointments= a.getAppointmentsByDate(today);
		boolean c=false;
		
		for(int i=0;i<appointments.size(); i++) {
			Appointment b= appointments.get(i);
			
			if(b.getDepartment().getDepartmentName().equals(spacialtyClinic.getDepartmentName())) {
				b.showAppointmentInformation();
				JOptionPane.showMessageDialog(null,"--------------------");
				c=true;
			}
		}
		if(!c) {
			JOptionPane.showMessageDialog(null,"نوبتی برای امرئز ثبت نشده است.");
		}
	}
	public void showDepartmentsBudget() {
		for(int i=0; i<departments.size(); i++) {
			JOptionPane.showMessageDialog(null,"بخش: "+departments.get(i).getDepartmentName()+"\n"+"بودجه: "+departments.get(i).getBudget());
		}
	}
	
	
	
}



