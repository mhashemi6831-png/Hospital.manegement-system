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
			this.shifts=new ArrayList<>();
		
			this.emergency = new Department ("Emergency",10, 100000);
			this.spacialtyClinic = new Department ("Spacialty Clinic",15, 10000);
			this.inPatientWard = new Department ("In Patient Ward",20, 100000);
		
			addDepartment(emergency);
			addDepartment(spacialtyClinic);
			addDepartment(inPatientWard);
			
			
			this.morning=new Shift("صبح",null,null,LocalTime.of(8, 00),LocalTime.of(16, 00));
			this.evening=new Shift("عصر",null,null,LocalTime.of(16, 00),LocalTime.of(00, 00));
			this.night=new Shift("شب",null,null,LocalTime.of(00, 00),LocalTime.of(8, 00));
			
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
 			System.out.println("این بیمار در بخش بستری است.");
 		}
 		Appointment appointment= new Appointment(patient,doctor,inPatientWard,LocalDate.now(), LocalTime.now());
 		appointment.setAppointmentStatus("شد پذیرش.");
 		appointments.add(appointment);
 		inPatientWard.addPatient(patient);
 		createBill(patient,inPatientWard);
 	}
 	public void emergency(Patient patient, Doctor doctor) {
 		Appointment appointment;
 		if(emergency.getCurrentPatients()<emergency.getCapacity()) {
 			
 			if(!checkDocShift(doctor,LocalDate.now(),LocalTime.now())) {
 	 			System.out.println("دکتر موردنظر در اورژانس حضور ندارد.");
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
 	 		createBill(patient, emergency);
 	 		return;
 		}else {
 			System.out.println("ظرفیت اورژانس تکمیل است؛ بیمار به بخش دیگر منتقل می شود.");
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
 			createBill(patient, emergency);
 			return;
 		}
 		
 		System.out.println("هشدار وضعیت بحرانی: ظرفیت بخش ها تکمیل است و بیمار اورژانسی جدید وارد شد.");
 		appointment= new Appointment(patient, doctor,emergency, LocalDate.now(), LocalTime.now());
 		appointment.setAppointmentStatus(" خازج از ظرفیت اورژانسی");
			appointments.add(appointment);
			emergency.addPatient(patient);
			createBill(patient, emergency);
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
 			System.out.println("تاریخ وارد شده نامتعبر است.");
 			return;
 		}
 		
 		if(LocalDate.now().equals(date) && time.isBefore(LocalTime.now())) {
 			System.out.println("زمان وارد شده نامتعبر است.");
 			return;
 		}
 		if( !((!time.isBefore(LocalTime.of(8, 0)) && time.isBefore(LocalTime.of(11, 30))) || (!time.isBefore(LocalTime.of(16, 0)) && time.isBefore(LocalTime.of(19, 30)))) ) {
 			System.out.println("زمان وارد شده نامتعبر است.");
 			return;
 		}
 		
 		if (countDepAppointments(spacialtyClinic,date)==5) {
 			System.out.println(".است تکمیل روز این در کلینیک ظرفیت");
 			return;
 		}
 		if(!checkDocShift(doctor,date,time)) {
 			System.out.println("دکتر مورد نظر در این رمان در کلینیک حضور ندارد.");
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
 			createBill(patient, spacialtyClinic);
 	}
 	public void completeVisit(String appointmentId) {
 		Appointment a= findAppointmentById(appointmentId);
 		
 		if(a==null) {
 			System.out.println("نوبت موردنظر موجود نیست.");
 			return;
 		}
 		
 		a.setAppointmentStatus(".شد ویزیت");
 		a.getDepartment().removePatient(a.getPatient());
 	}
	public void removeDeprtmenyts(Department department) {
		departments.remove(department);
	}
	public void showDepartmentsn() {
		for(int i=0; i<departments.size(); i++) {
			System.out.println(departments.get(i).getDepartmentName());
		}
	}
	public void showDepartmentsInfo() {
		for(int i=0; i<departments.size(); i++) {
			departments.get(i).showDepartmentInformation();
		}
	}
	public void showDoctorsn() {
		for(int i=0; i<departments.size(); i++) {
			System.out.println("بخش:"+departments.get(i).getDepartmentName());
			
			for(int j=0; j<departments.get(i).getDoctorsList().size();j++){
				System.out.println(departments.get(i).getDoctorsList().get(j).getName());
			}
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
	public Bill createBill(Patient patient, Department department) {
		Bill bill= new Bill (patient, department);
		billingSystem.addBill(bill);
		addDepartmentCost(bill);
		return bill;
	}
	public void addDepartmentCost(Bill bill) {
		if(bill.getDepartment()== inPatientWard) {
			bill.addCost("اتاق:", 400000);
			bill.addCost("دارو:", 500000);
			bill.addCost("تغذیه:", 500000);
			bill.addCost("خدمات سایر:", 300000);
		}else if(bill.getDepartment()== emergency) {
			bill.addCost("اورژانسی خدمات:", 500000);
			bill.addCost("دارو:",400000 );
		}else if(bill.getDepartment()== spacialtyClinic) {
			bill.addCost("ویزیت", 400000);
		}
	}
	public void payBill(Bill bill) {
		if(bill.getPaymentStatus().equals("شد پرداخت.")) {
			System.out.println("است شده پرداخت موردنظر حساب صورت.");
			return;
		}
		bill.setPaymentStatus("شد پرداخت.");
		bill.setPaymentDay(LocalDate.now());
		billingSystem.addIncome(bill);
		addDepartmentIncome(bill);
		bill.getDepartment().addBudget(bill.getAmount());
	}
	public void addDepartmentIncome(Bill bill) {
		if(bill.getDepartment()==emergency) {
			billingSystem.addEmergencyIncome(bill);
		}
		else if(bill.getDepartment()==spacialtyClinic) {
			billingSystem.addSpacialtyIncome(bill);
		}
		else if(bill.getDepartment()==inPatientWard) {
			billingSystem.addInPatientWardIncome(bill);
		}
	}
	public void setDocShift(Doctor doctor, LocalDate date, Shift selectedShift) {
		
		if(selectedShift != morning && selectedShift != evening && selectedShift != night) {
			
			System.out.println("شیفت انتخاب شده معتبر نمی باشد.");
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
			System.out.println("انتخاب شیفت برای دکتر مجاز نیست.");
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
	public int getDailyIncome(LocalDate date) {
		int dailyIncome=0;
		
		for(int i=0; i<billingSystem.getBills().size(); i++) {
			Bill a= billingSystem.getBills().get(i);
			
			if(a.getPaymentStatus().equals("شد پرداخت.") && a.getPaymentDay()!=null && a.getPaymentDay().equals(date)) {
				dailyIncome+=a.getAmount();
			}
		}
		return dailyIncome;
	}
	public void showDailyIncome(LocalDate date) {
		System.out.println("درآمد روز" +date+ ": " +getDailyIncome(date));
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
		emergency.getPatientsList();
		System.out.println("-----------------");
		System.out.println("بخش بستری:");
		inPatientWard.getPatientsList();
		System.out.println("-----------------");
		System.out.println("کلینیک:");
		spacialtyClinic.getPatientsList();
	}
	public void showAllDoctors() {
		System.out.println("بخش اورژانس:");
		emergency.getDoctorsList();
		System.out.println("-----------------");
		System.out.println("بخش بستری:");
		inPatientWard.getDoctorsList();
		System.out.println("-----------------");
		System.out.println("کلینیک:");
		spacialtyClinic.getDoctorsList();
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
	
	
	public static void main(String[] args) {
		
		
		
	}
	
	
	
}



