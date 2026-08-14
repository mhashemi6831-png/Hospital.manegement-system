import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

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
	
	
 	public void addDepartment(Department department) { 
		departments.add(department);
	}
 	public void admit (Patient patient, Doctor doctor) {
 		
 		if(inPatientWard.getCurrentPatients()==inPatientWard.getCapacity()) {
 			System.out.println("ظرفیت بخش تکمیل است.");
 			return;
 		}
 		
 		if(countDocPatients(doctor)==1) {
 			System.out.println(".است تکمیل موردنظر پزشک بیماران ظرفیت");
 			return;
 		}
 		
 		if(inPatientWard.hasPatient(patient)) {
 			System.out.println("بیمار قبلا در بخش ثبت شده است.");
 		}
 		
 		Appointment appointment= new Appointment(patient,doctor,inPatientWard,LocalDate.now(), LocalTime.now());
 		appointment.setAppointmentStatus("شد پذیرش.");
 		appointments.add(appointment);
 		inPatientWard.addPatient(patient);
 		billingSystem.createBill(patient,inPatientWard);
 	}
 	public void emergency(Patient patient, Doctor doctor) {
 		Appointment appointment;
 		
 		if(emergency.getCurrentPatients()<emergency.getCapacity()) {
 			
 			if(!checkDocShift(doctor,LocalDate.now(),LocalTime.now())) {
 	 			System.out.println("ندارد حضور اورژانس در موردنظر دکتر.");
 	 			return;
 			}
 			
 			if(countDocEmPatients(doctor)==2) {
 	 			System.out.println(".است تکمیل موردنظر پزشک بیماران ظرفیت");
 	 			return;
 	 		}
 			
 			 appointment= new Appointment(patient, doctor,emergency, LocalDate.now(), LocalTime.now());
 			appointment.setAppointmentStatus("اورژانسی");
 			appointments.add(appointment);
 	 		emergency.addPatient(patient);
 	 		billingSystem.createBill(patient, emergency);
 	 		return;
 		}else {
 			System.out.println(".شود می منتقل دیگر بخش به بیمار است نکمیل اورژانس ؛ظرفیت");
 		}
 		
 		if(inPatientWard.getCurrentPatients()<inPatientWard.getCapacity()) {
 			
 			if(countDocPatients(doctor)==2) {
 	 			System.out.println(".است تکمیل موردنظر پزشک بیماران ظرفیت");
 	 			return;
 	 		}
 			
 			appointment= new Appointment(patient, doctor,inPatientWard, LocalDate.now(), LocalTime.now());
 			appointment.setAppointmentStatus("اورژانسی");
 			appointments.add(appointment);
 			inPatientWard.addPatient(patient);
 			billingSystem.createBill(patient, emergency);
 			return;
 		}
 		
 		System.out.println("هشدار وضعیت بحرانی: ظرفیت بخش ها تکمیل است و بیمار اورژانسی جدید وارد شد.");
 		appointment= new Appointment(patient, doctor,emergency, LocalDate.now(), LocalTime.now());
 		appointment.setAppointmentStatus(" خازج از ظرفیت اورژانسی");
			appointments.add(appointment);
			emergency.addPatient(patient);
			billingSystem.createBill(patient, emergency);
 	}
 	public void disCharge (Patient patient, Department department) {
 		if (department.getCurrentPatients()==0) {
 			System.out.println("!است خالی بخش");
 			return;
 		}
 		department.removePatient(patient);
 		for(int i=0; i<appointments.size(); i++) {
 			Appointment a= appointments.get(i);
 			if(a.getPatient()==patient && a.getDepartment()==department) {
 				a.setAppointmentStatus(".شد ترخیص");
 				
 			}
 		}
 		if (department.getCurrentPatients()==0) {
 			System.out.println("شد تخلیه کامل طور به بخش.");
 			billingSystem.addDepartmentReward(department);
 		}
 	}
 	public void visit(Patient patient, Doctor doctor, LocalDate date, LocalTime time) {
 		
 		if(date.isBefore(LocalDate.now())) {
 			System.out.println("است نامعتبر شده وارد تاریخ.");
 			return;
 		}
 		
 		if(LocalDate.now().equals(date) && time.isBefore(LocalTime.now())) {
 			System.out.println("است نامعتبر شده وارد زمان.");
 			return;
 		}
 		if( !((!time.isBefore(LocalTime.of(8, 0)) && time.isBefore(LocalTime.of(11, 30))) || (!time.isBefore(LocalTime.of(16, 0)) && time.isBefore(LocalTime.of(19, 30)))) ) {
 			System.out.println("است نامعتبر شده وارد زمان.");
 			return;
 		}
 		
 		if (countDepAppointments(spacialtyClinic,date)==5) {
 			System.out.println(".است تکمیل روز این در کلینیک ظرفیت");
 			return;
 		}
 		if(!checkDocShift(doctor,date,time)) {
 			System.out.println("ندارد حضور کلینیک در موردنظر زمان در دکنر.");
 			return;
 		}
 		if(countDocAppointments(doctor,date)==2) {
 			System.out.println(".است تکمیل روز این در موردنظر پزشک نوبت ظرفیت");
 			return;
 		}
 		if(checkAppointmentTime(doctor,date,time)) {
 			System.out.println(".است شده رزرو قبلا موردنظر پزشک برای ساعت این");
 			return;
 		}
 			Appointment appointment= new Appointment(patient, doctor,spacialtyClinic, date, time);
 			appointments.add(appointment);
 			spacialtyClinic.addPatient(patient);
 			billingSystem.createBill(patient, spacialtyClinic);
 	}
 	public void completeVisit(String appointmentId) {
 		Appointment a= findAppointmentById(appointmentId);
 		
 		if(a==null) {
 			System.out.println("نیست موجود موردنظر نوبت.");
 			return;
 		}
 		
 		a.setAppointmentStatus(".شد ویزیت");
 		a.getDepartment().removePatient(a.getPatient());
 	}
	public void showDepartmentsName() {
		for(int i=0; i<departments.size(); i++) {
			System.out.println(departments.get(i).getDepartmentName());
		}
	}
	public void showDepartmentsInformation() {
		for(int i=0; i<departments.size(); i++) {
			departments.get(i).showDepartmentInformation();
			System.out.println("---------------");
		}
	}
	public int countDocAppointments(Doctor doctor, LocalDate date) {
		int count=0;
		
		for(int i=0; i<appointments.size();i++) {
			Appointment a= appointments.get(i);
			if(a.getDoctor()== doctor && a.getAppointmentDate().equals(date)&& !a.getAppointmentStatus().equals(".شد ویزیت")) {
				count++;
			}
		}
		return count;
	}
	public int countDepAppointments(Department department, LocalDate date) {
		int count=0;
		
		for(int i=0; i<appointments.size();i++) {
			Appointment a= appointments.get(i);
			
			if(a.getDepartment()==department  && a.getAppointmentDate().equals(date)&& !a.getAppointmentStatus().equals(".شد ویزیت")) {
				count++;
			}
		}
		return count;
	}
	public boolean checkAppointmentTime(Doctor doctor, LocalDate date, LocalTime time) {
		for (int i=0; i<appointments.size(); i++) {
			Appointment a = appointments.get(i);
			if(a.getDoctor()==doctor && a.getAppointmentDate().equals(date) && a.getAppointmentTime().equals(time)) {
				return true;
			}
		}
		return false;
	}
	public int countDocPatients(Doctor doctor) {
		int count=0;
		for(int i=0; i<appointments.size(); i++) {
			Appointment a= appointments.get(i);
			if(a.getDoctor()== doctor && a.getDepartment()== inPatientWard && !a.getAppointmentStatus().equals(".شد ترخیص")) {
				count++;
			}
		}
		return count;
	}
	public int countDocEmPatients(Doctor doctor) {
		int count=0;
		for(int i=0; i<appointments.size(); i++) {
			Appointment a= appointments.get(i);
			if(a.getDoctor()== doctor && a.getDepartment()==emergency &&!a.getAppointmentStatus().equals(".شد ترخیص")) {
				count++;
			}
		}
		return count;
	}
	public void setDocShift(Doctor doctor, LocalDate date, Shift selectedShift) {
		
		if(selectedShift != morning && selectedShift != evening && selectedShift != night) {
			
			System.out.println("است معتبر نا شده انتخاب شیفت.");
			return;
		}
		
		int count=0;
		
		for(int i=0;i<shifts.size();i++ ) {
			Shift a= shifts.get(i);
			
			if(a.getDoctor()==doctor && a.getDate().equals(date)) {
				count++;
			}
		
		}
		
		if(count==2) {
			System.out.println("نیست مجاز دکتر برای شیفت انتخاب.");
			return;
			}
		
		int count2=0;
		for(int i=0;i<shifts.size();i++ ) {
			Shift a= shifts.get(i);
			if(a.getShiftName().equals(selectedShift.getShiftName()) && a.getDate().equals(date) && spacialtyClinic.getDoctorsList().contains(a.getDoctor()) && spacialtyClinic.getDoctorsList().contains(doctor)) {
				count2++;
			}
			
		}
		if(count2==3) {
			System.out.println("ظرفیت این شیفت تکمیل است.");
			return;
		}
		
		int count3=0;
		for(int i=0;i<shifts.size();i++ ) {
			Shift a= shifts.get(i);
			if(a.getShiftName().equals(selectedShift.getShiftName()) && a.getDate().equals(date) && emergency.getDoctorsList().contains(a.getDoctor()) &&  emergency.getDoctorsList().contains(doctor)) {
				count3++;
			}
			
		}
		if(count3==3) {
			System.out.println("ظرفیت این شیفت تکمیل است.");
			return;
		}
		
		if(spacialtyClinic.getDoctorsList().contains(doctor) && selectedShift==night) {
			System.out.println("شیفت برای دکتر موردنظر معتبر نمی باشد.");
			return;
		}
			
		
		Shift shift= new Shift(selectedShift.getShiftName(),doctor,date,selectedShift.getStartTime(),selectedShift.getEndTime());
		shifts.add(shift);
		System.out.println("شیفت با موفقیت ثبت شد.");
	}
	public boolean checkDocShift(Doctor doctor, LocalDate date, LocalTime time) {

	    for (int i = 0; i < shifts.size(); i++) {

	        Shift a = shifts.get(i);
	        if (a.getDoctor() == doctor && a.getDate().equals(date)) {
	        	
	        	
	        	 if (a.getEndTime().equals(LocalTime.of(0, 0))) {
	        		 if (!time.isBefore(a.getStartTime())) {
		                    return true;
	        		 }

	        	 } else {

	                if (time.isBefore(a.getEndTime())
	                        && !time.isBefore(a.getStartTime())) {
	                    return true;
	                }
	            }
	        }
	    }

	    return false;
	}
	public void showWaitingAppointments() {
		LocalDate today= LocalDate.now();
		LocalTime now= LocalTime.now();
		
		for(int i=0; i<appointments.size(); i++) {
			Appointment a = appointments.get(i);
			
			if(a.getDepartment()==spacialtyClinic && ((a.getAppointmentDate().equals(today) && !a.getAppointmentTime().isBefore(now)) || a.getAppointmentDate().isAfter(today))) {
				a.showAppointmentInformation();
				System.out.println("------------------");
			}
			
			
		}
	}
	public void addAppointment(Appointment appointment) {
		appointments.add(appointment);
	}
	public Appointment findAppointmentById(String appointmentId) {
		
		for(int i=0; i<appointments.size(); i++) {
			Appointment a= appointments.get(i);
			
			if(a.getAppointmentId().equals(appointmentId)) {
				return a;
			}
		}
		return null;
	}
	public void showAllPatients() {
		System.out.println("بخش اورژانس:");
		System.out.println(emergency.getPatientsList());
		System.out.println("-----------------");
		System.out.println("بخش بستری:");
		System.out.println(inPatientWard.getPatientsList());
		System.out.println("-----------------");
		System.out.println("کلینیک:");
		System.out.println(spacialtyClinic.getPatientsList());
	}
	public void showAllDoctors() {
		System.out.println("بخش اورژانس:");
		System.out.println(emergency.getDoctorsList());
		System.out.println("-----------------");
		System.out.println("بخش بستری:");
		System.out.println(inPatientWard.getDoctorsList());
		System.out.println("-----------------");
		System.out.println("کلینیک:");
		System.out.println(spacialtyClinic.getDoctorsList());
	}
	public void showTodayAdmissions() {
		LocalDate today= LocalDate.now();
		
		for(int i=0; i<appointments.size(); i++) {
			Appointment a=appointments.get(i);
			
			if(a.getAppointmentDate().equals(today) && a.getDepartment()==emergency) {
				System.out.println("اورژانس");
				a.showAppointmentInformation();
				System.out.println("-------------");
			}
			
			if(a.getAppointmentDate().equals(today) && a.getDepartment()==inPatientWard) {
				System.out.println("بستری:");
				a.showAppointmentInformation();
			}
		}
	}
	public void showTodayDoctorAppointment(Doctor doctor) {
		LocalDate today= LocalDate.now();
		
		for(int i=0; i<appointments.size(); i++) {
			Appointment a=appointments.get(i);
			
			if(a.getDoctor()==doctor && a.getAppointmentDate().equals(today)) {
				a.showAppointmentInformation();
				System.out.println("----------------");
			}
		}
		
	}
	public void showShiftsByDate(LocalDate date) {
		
		for(int i=0; i<shifts.size(); i++) {
			Shift a=shifts.get(i);
			
			if(a.getDate().equals(date) && emergency.getDoctorsList().contains(a.getDoctor())) {
				System.out.println("اورژانس بخش");
				a.showShiftInformation();
				System.out.println(".................");
			}
			System.out.println("--------------------");
			
			if(a.getDate().equals(date) && spacialtyClinic.getDoctorsList().contains(a.getDoctor())) {
				System.out.println("بخش و کلینیک");
				a.showShiftInformation();
				System.out.println(".................");
			}
		}
	}
	
	
	
	
	
}



