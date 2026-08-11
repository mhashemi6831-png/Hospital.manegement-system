import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Hospital {
	
	private  ArrayList<Department> departments;
	private ArrayList<Appointment> appointments;
	private Department emergency;
	private Department inPatientWard;
	private Department spacialtyClinic;
	private ArrayList <Bill> bills;
	private BillingSystem billingSystem;
	private ArrayList<Shift> shifts;
	private Shift morning;
	private Shift evening;
	private Shift night;
	
	
		public Hospital() {
		
			this.departments= new ArrayList<>();
			this.appointments= new ArrayList<>();
			this.bills= new ArrayList<>();
			this.billingSystem=new BillingSystem();
			this.shifts=new ArrayList<>();
		
			this.emergency = new Department ("Emergency", 3, 100000);
			this.spacialtyClinic = new Department ("Spacialty Clinic",5, 10000);
			this.inPatientWard = new Department ("In Patient Ward", 5, 100000);
		
			addDepartment(emergency);
			addDepartment(spacialtyClinic);
			addDepartment(inPatientWard);
		
		
			Doctor doctor1 = new Doctor( "رفیعی رسول" ,"7375943870" , 31 ,  "09127374464" ,  "آ", "575478976445", "اورژانس طب");
			Doctor doctor2 = new Doctor( "کاظمی مبینا","8365927463", 33 ,  "09168374768",  "ب", "575478976465", "اورزانس طب");
			Doctor doctor3 = new Doctor( "شناس حق سعید","10437562946", 34 ,  "09365867564", "نا", "575478264896", "عمومی");
			Doctor doctor4 = new Doctor( "حسینی علیرضا","1375947346", 29 ,  "09384756145", "بل", "985678976445", "عمومی");
			Doctor doctor5 = new Doctor( "احمدی پروانه","2659656486", 45 ,  "09265768936", "یف", "985678948592", "چشم");
			Doctor doctor6 = new Doctor( "گرچی بهزاد","5913496528", 46,  "09364867241", "م", "250588976445","چشم");
			Doctor doctor7 = new Doctor( "سلیمی فائزه","856439563", 38,  "09165836698", "ع", "250588193746","چشم");
			Doctor doctor8 = new Doctor("فرحی طوبی" , "4659265856", 40,  "092647665645", "ئد", "020988976445","قرنیه فلوشیپ");
			Doctor doctor9 = new Doctor( "مولایی کاوه", "2768564937", 47,  "09274658375", "قث", "020658376445","چشم سطح های بیماری فلوشیپ");
			
		
			emergency.addDoctor(doctor1);
			emergency.addDoctor(doctor2);
			emergency.addDoctor(doctor3);
			emergency.addDoctor(doctor4);
			spacialtyClinic.addDoctor(doctor5);
			spacialtyClinic.addDoctor(doctor6);
			spacialtyClinic.addDoctor(doctor7);
			spacialtyClinic.addDoctor(doctor8);
			spacialtyClinic.addDoctor(doctor9);
			inPatientWard.addDoctor(doctor5);
			inPatientWard.addDoctor(doctor6);
			inPatientWard.addDoctor(doctor7);
			inPatientWard.addDoctor(doctor8);
			inPatientWard.addDoctor(doctor9);
			
			
			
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
 	public void completeVisit(Appointment appointment) {
 		appointment.setAppointmentStatus(".شد ویزیت");
 		appointment.getDepartment().removePatient(appointment.getPatient());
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
		bills.add(bill);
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
			if(a.getshiftName().equals(selectedShift.getshiftName()) && a.getDate().equals(date) && spacialtyClinic.getDoctorsList().contains(a.getDoctor()) && spacialtyClinic.getDoctorsList().contains(doctor)) {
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
			if(a.getshiftName().equals(selectedShift.getshiftName()) && a.getDate().equals(date) && emergency.getDoctorsList().contains(a.getDoctor()) &&  emergency.getDoctorsList().contains(doctor)) {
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
			
		
		Shift shift= new Shift(selectedShift.getshiftName(),doctor,date,selectedShift.getStartTime(),selectedShift.getEndTime());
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
	
	
	
	
	
	public static void main(String[] args) {

	    Hospital hospital = new Hospital();

	    Doctor doctor1 = hospital.getEmergency().getDoctorsList().get(0);
	    Doctor doctor2 = hospital.getEmergency().getDoctorsList().get(1);
	    Doctor doctor3 = hospital.getEmergency().getDoctorsList().get(2);
	    Doctor doctor4 = hospital.getEmergency().getDoctorsList().get(3);

	    LocalDate today = LocalDate.now();

	    // شیفت شب 4 دکتر
	    hospital.setDocShift(doctor1, today, hospital.night);
	    hospital.setDocShift(doctor2, today, hospital.night);
	    hospital.setDocShift(doctor3, today, hospital.night);
	    hospital.setDocShift(doctor4, today, hospital.night);


	    Patient patient1 = new Patient(
	            "بیمار یک", "1111111111", 20,
	            "09120000001", "تهران",
	            "P001", "A+", "اورژانسی",
	            "تست", "09121111111"
	    );

	    Patient patient2 = new Patient(
	            "بیمار دو", "2222222222", 21,
	            "09120000002", "تهران",
	            "P002", "B+", "اورژانسی",
	            "تست", "09122222222"
	    );

	    Patient patient3 = new Patient(
	            "بیمار سه", "3333333333", 22,
	            "09120000003", "تهران",
	            "P003", "O+", "اورژانسی",
	            "تست", "09123333333"
	    );

	    Patient patient4 = new Patient(
	            "بیمار چهار", "4444444444", 23,
	            "09120000004", "تهران",
	            "P004", "AB+", "اورژانسی",
	            "تست", "09124444444"
	    );

	    Patient patient5 = new Patient(
	            "بیمار پنج", "5555555555", 24,
	            "09120000005", "تهران",
	            "P005", "A+", "اورژانسی",
	            "تست", "09125555555"
	    );

	    Patient patient6 = new Patient(
	            "بیمار شش", "6666666666", 25,
	            "09120000006", "تهران",
	            "P006", "B+", "اورژانسی",
	            "تست", "09126666666"
	    );

	    Patient patient7 = new Patient(
	            "بیمار هفت", "7777777777", 26,
	            "09120000007", "تهران",
	            "P007", "O+", "اورژانسی",
	            "تست", "09127777777"
	    );

	    Patient patient8 = new Patient(
	            "بیمار هشت", "8888888888", 27,
	            "09120000008", "تهران",
	            "P008", "AB+", "اورژانسی",
	            "تست", "09128888888"
	    );

	    Patient patient9 = new Patient(
	            "بیمار نه", "9999999999", 28,
	            "09120000009", "تهران",
	            "P009", "A+", "اورژانسی",
	            "تست", "09129999999"
	    );


	    System.out.println("=================================");
	    System.out.println("تست وضعیت بحرانی اورژانس");
	    System.out.println("=================================");


	    // 3 بیمار → اورژانس پر می‌شود
	    System.out.println("---- بیمار 1 ----");
	    hospital.emergency(patient1, doctor1);

	    System.out.println("---- بیمار 2 ----");
	    hospital.emergency(patient2, doctor2);

	    System.out.println("---- بیمار 3 ----");
	    hospital.emergency(patient3, doctor3);


	    // 5 بیمار → بستری پر می‌شود
	    System.out.println("---- بیمار 4 ----");
	    hospital.emergency(patient4, doctor1);

	    System.out.println("---- بیمار 5 ----");
	    hospital.emergency(patient5, doctor2);

	    System.out.println("---- بیمار 6 ----");
	    hospital.emergency(patient6, doctor3);

	    System.out.println("---- بیمار 7 ----");
	    hospital.emergency(patient7, doctor4);

	    System.out.println("---- بیمار 8 ----");
	    hospital.emergency(patient8, doctor1);


	    // هر دو بخش پر هستند
	    System.out.println("---- بیمار 9 ----");
	    hospital.emergency(patient9, doctor2);
	}
	
	
	
	
}



