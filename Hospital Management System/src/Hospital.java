import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Hospital {
	
	private  ArrayList<Department> departments;
	private ArrayList<Appointment> appointments;
	private Department emergency;
	private Department inPatientWard;
	private Department spacialtyClinic;
	
	
		public Hospital() {
		this.departments= new ArrayList<>();
		this.appointments= new ArrayList<>();
		
		this.emergency = new Department ("Emergency", 3);
		this.spacialtyClinic = new Department ("Spacialty Clinic",5 );
		this.inPatientWard = new Department ("In Patient Ward", 5);
		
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
		Doctor doctor10 = new Doctor("رادمنش ملیکا" , "2305670047", 38,  "098274657433", "دئ", "973678376445","بیهوشی");
		Doctor doctor11 = new Doctor( "صالحی حامد", "0481937529", 46,  "0947565781", "چ", "876658374936 ","بیهوشی");
		
		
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
		inPatientWard.addDoctor(doctor10);
		inPatientWard.addDoctor(doctor11);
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
 		if(countDocPatients(doctor)==1) {
 			System.out.println(".است تکمیل موردنظر پزشک بیماران ظرفیت");
 			return;
 		}
 		Appointment appointment= new Appointment(patient,doctor,inPatientWard,LocalDate.now(), LocalTime.now());
 		appointment.setAppointmentStatus("شد پذیرش.");
 		appointments.add(appointment);
 		inPatientWard.addPatient(patient);
 	}
 	public void emergency(Patient patient, Doctor doctor) {
 		if(countDocEmPatients(doctor)==1) {
 			System.out.println(".است تکمیل روز این در موردنظر پزشک بیماران ظرفیت");
 			return;
 		}
 		Appointment appointment= new Appointment(patient, doctor,emergency, LocalDate.now(), LocalTime.now());
 		appointment.setAppointmentStatus("اورژانسی");
 		appointments.add(appointment);
 		emergency.addPatient(patient);
 	}
 	public void disCharge (Patient patient, Department department) {
 		department.removePatient(patient);
 		for(int i=0; i<appointments.size(); i++) {
 			Appointment a= appointments.get(i);
 			if(a.getPatient()==patient && a.getDepartment()==department) {
 				a.setAppointmentStatus(".شد ترخیص");
 			}
 		}
 		if (department.getCurrentPatients()==0) {
 			System.out.println("شد تخلیه کامل طور به بخش.");
 			//prize
 		}
 	}
 	public void visit(Patient patient, Doctor doctor, LocalDate date, LocalTime time) {
 		if (countDepAppointments(spacialtyClinic,date)==5) {
 			System.out.println(".است تکمیل روز این در کلینیک ظرفیت");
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
 	}
 	public void completeVisit(Appointment appointment) {
 		appointment.setAppointmentStatus(".شد ویزیت");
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
	
	
}
