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
		
		this.departments=new ArrayList<>();
		this.appointments=new ArrayList<>();
		this.billingSystem=new BillingSystem();
		this.billingSystem.laodBills();
		this.shifts=new ArrayList<>();
		
		this.morning=new Shift("صبح", null, null, LocalTime.of(8, 00), LocalTime.of(16, 00));
		this.evening=new Shift("عصر", null, null, LocalTime.of(16, 00), LocalTime.of(00, 00));
		this.night=new Shift("شب", null, null, LocalTime.of(00, 00), LocalTime.of(8, 00));
		
		HospitalDAO hospitalDAO=new HospitalDAO();
		hospitalDAO.loadDepartments(this);
		emergency=departments.get(0);
		inPatientWard=departments.get(1);
		spacialtyClinic=departments.get(2);
		billingSystem.setDepartments(emergency, inPatientWard, spacialtyClinic);
		
		Doctor doctor1=new Doctor("رسول رفیعی","7402784546",31,"09657224836","آآآآآ","48221","طب اورژانس");
		Doctor doctor2=new Doctor("مبینا کاظمی","7639242728",33,"09765482119","ب ب ب","68255","طب اورژانس");
		Doctor doctor3=new Doctor("سعید حق شناس","7925430987",34,"09175332660","ن ن ن","83110","عمومی");
		Doctor doctor4=new Doctor("علیرضا حسینی","6519872603",29,"09128765432","ی ی ی","10384","عمومی");
		
		emergency.addDoctor(doctor1);
		emergency.addDoctor(doctor2);
		emergency.addDoctor(doctor3);
		emergency.addDoctor(doctor4);
		
		Doctor doctor5=new Doctor("پروانه احمدی","2684951739",49,"09358716824","ت ت ت", "82649","چشم");
		Doctor doctor6=new Doctor("بهزاد گرجی","1936726010",46, "09657284637","ح ح ح","92648","چشم");
		Doctor doctor7=new Doctor( "فائزه سلیمی","8167397622",38,"09186474900","ه ه ه","78156","چشم");
		Doctor doctor8=new Doctor("طوبی فرحی","8193682705",40,"09147562847","ق ق ق","56189","چشم، فلوشیپ قرنیه");
		Doctor doctor9=new Doctor("کاوه مولایی","1458763687",45,"09167378732","ث ث ث","61734","چشم، فلوشیپ بیماری های سطح چشم");
		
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
		
		
		DoctorDAO doctorDAO = new DoctorDAO();
		DepartmentDAO departmentDAO = new DepartmentDAO();
		Doctor[] allDoctors = {doctor1, doctor2, doctor3, doctor4,doctor5, doctor6, doctor7, doctor8, doctor9};
		
		for(int i=0; i<allDoctors.length; i++) {
			if(doctorDAO.findDoctorById(allDoctors[i].getId()) == null) {
				doctorDAO.addDoctor(allDoctors[i]);
			}
		}
		
		for(int i=0; i<4; i++) {
			if(!emergency.hasDoctor(allDoctors[i])) {
				departmentDAO.addDoctor(emergency, allDoctors[i]);
			}
		}
		
		for(int i=4; i<9; i++) {
			if(!spacialtyClinic.hasDoctor(allDoctors[i])) {
				departmentDAO.addDoctor(spacialtyClinic, allDoctors[i]);
			}
			
			if(!inPatientWard.hasDoctor(allDoctors[i])) {
				departmentDAO.addDoctor(inPatientWard, allDoctors[i]);
			}
		}
		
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
 			JOptionPane.showMessageDialog(null,"ظرفیت بیماران پزشک موردنظر تکمیل است.");
 			return;
 		}
 		
 		if(inPatientWard.hasPatient(patient)) {
 			JOptionPane.showMessageDialog(null,"بیمار قبلاً در بخش ثبت شده است.");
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
 				JOptionPane.showMessageDialog(null,"دکتر موردنظر در اورژانس حضور ندارد.");
 	 			return;
 			}
 			
 			if(countDocEmPatients(doctor)==2) {
 	 			JOptionPane.showMessageDialog(null,"ظرفیت بیماران پزشک موردنظر تکمیل است.");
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
 			JOptionPane.showMessageDialog(null,"ظرفیت اورژانس تکمیل است؛ بیمار به بخش دیگری منتقل می‌شود.");
 		}
 		
 		if(inPatientWard.getCurrentPatients()<inPatientWard.getCapacity()) {
 			
 			if(countDocPatients(doctor)==2) {
 				JOptionPane.showMessageDialog(null,"ظرفیت بیماران پزشک موردنظر تکمیل است.");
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
 		
 		JOptionPane.showMessageDialog(null,"هشدار وضعیت بحرانی: ظرفیت بخش‌ها تکمیل است و بیمار اورژانسی جدید وارد شد.");
 		appointment= new Appointment(patient, doctor,emergency, LocalDate.now(), LocalTime.now());
 		appointment.setAppointmentStatus("خارج از ظرفیت اورژانسی");
 		appointmentDAO3.addAppointment(appointment);
 		appointments.add(appointment);
 		emergency.addPatient(patient);
 		departmentDAO3.addPatient(emergency, patient);
 		billingSystem.createBill(patient, emergency);
 	}
 	public void disCharge(Patient patient, Department department) {

 	    if(department.getCurrentPatients()==0) {
 	        JOptionPane.showMessageDialog(null,"بخش خالی است!");
 	        return;
 	    }
 	    DepartmentDAO departmentDAO3= new DepartmentDAO();
 	    AppointmentDAO appointmentDAO3= new AppointmentDAO();

 	    if(!department.hasPatient(patient)) {
 	        JOptionPane.showMessageDialog(null,"بیمار موردنظر در این بخش نیست.");
 	        return;
 	    }
 	    boolean removed=departmentDAO3.removePatient(department,patient);

 	    if(!removed) {
 	        JOptionPane.showMessageDialog(null,"حذف بیمار از سیستم انجام نشد.");
 	        return;
 	    }
 	    department.removePatient(patient);

 	    for(int i=0; i<appointments.size();i++) {
 	        Appointment a=appointments.get(i);

 	        if(a.getPatient().getPatientId().equals(patient.getPatientId()) &&
 	           a.getDepartment().getDepartmentName().equals(department.getDepartmentName())) {

 	            a.setAppointmentStatus("ترخیص شد.");
 	            appointmentDAO3.updateAppointmentStatus(a);
 	        }
 	    }
 	    if(department.getCurrentPatients()==0) {
 	        JOptionPane.showMessageDialog(null,"بخش به طور کامل تخلیه شد.");
 	        billingSystem.addDepartmentReward(department);
 	    }
 	}
 	public void visit(Patient patient, Doctor doctor, LocalDate date, LocalTime time) {
 		
 		if(date.isBefore(LocalDate.now())) {
 			JOptionPane.showMessageDialog(null,"تاریخ واردشده نامعتبر است.");
 			return;
 		}
 		
 		if(LocalDate.now().equals(date) && time.isBefore(LocalTime.now())) {
 			JOptionPane.showMessageDialog(null,"زمان واردشده نامعتبر است.");
 			return;
 		}
 		
 		if( !((!time.isBefore(LocalTime.of(8, 0)) && time.isBefore(LocalTime.of(11, 30))) || (!time.isBefore(LocalTime.of(16, 0)) && time.isBefore(LocalTime.of(19, 30)))) ) {
 			JOptionPane.showMessageDialog(null,"زمان واردشده نامعتبر است.");
 			return;
 		}
 		
 		if (countDepAppointments(spacialtyClinic,date)==6) {
 			JOptionPane.showMessageDialog(null,"ظرفیت کلینیک در این روز تکمیل است.");
 			return;
 		}
 		
 		if(!checkDocShift(doctor,date,time)) {
 			JOptionPane.showMessageDialog(null,"دکتر در زمان موردنظر در کلینیک حضور ندارد.");
 			return;
 		}
 		
 		if(countDocAppointments(doctor,date)==2) {
 			JOptionPane.showMessageDialog(null,"ظرفیت نوبت‌های پزشک موردنظر در این روز تکمیل است.");
 			return;
 		}
 		
 		if(checkAppointmentTime(doctor,date,time)) {
 			JOptionPane.showMessageDialog(null,"این ساعت برای پزشک موردنظر قبلاً رزرو شده است.");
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
 	    Appointment a = findAppointmentById(appointmentId);
 	    if(a == null) {
 	        JOptionPane.showMessageDialog(null, "نوبت موردنظر موجود نیست.");
 	        return;
 	    }
 	    if(a.getAppointmentStatus().equals("ویزیت شد.")) {
 	        JOptionPane.showMessageDialog(null, "این نوبت قبلاً تکمیل شده است.");
 	        return;
 	    }
 	    a.setAppointmentStatus("ویزیت شد.");
 	    AppointmentDAO appointmentDAO3 = new AppointmentDAO();
 	    appointmentDAO3.updateAppointmentStatus(a);
 	    Patient patient = a.getPatient();
 	    if(a.getDepartment().getDepartmentName().equals(spacialtyClinic.getDepartmentName())) {
 	        for(int i = spacialtyClinic.getPatientsList().size() - 1; i >= 0; i--) {
 	            Patient p = spacialtyClinic.getPatientsList().get(i);
 	            if(p.getPatientId().equals(patient.getPatientId())) {
 	                spacialtyClinic.removePatient(p);
 	                break;
 	            }
 	        }
 	        DepartmentDAO departmentDAO3 = new DepartmentDAO();
 	        departmentDAO3.removePatient(spacialtyClinic, patient);
 	    }
 	}
 	public void showDepartmentsName() {
		String departmentsName="";
		
		for(int i=0; i<departments.size(); i++) {
			departmentsName+=departments.get(i).getDepartmentName()+"\n";
		}
		JOptionPane.showMessageDialog(null,departmentsName);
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
			
			if(!a.getAppointmentStatus().equals("ویزیت شد.")) {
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
			
			if(!a.getAppointmentStatus().equals("ویزیت شد.")) {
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
			
			if(!a.getAppointmentStatus().equals("ترخیص شد.")) {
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
			
			if(!a.getAppointmentStatus().equals("ترخیص شد.")) {
				count++;
			}
		}
		return count;
	}
	public void setDocShift(Doctor doctor, LocalDate date, Shift selectedShift) {
		
		if(selectedShift != morning && selectedShift != evening && selectedShift != night) {
			JOptionPane.showMessageDialog(null,"شیفت انتخاب‌شده معتبر نیست.");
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
			JOptionPane.showMessageDialog(null,"انتخاب شیفت برای دکتر مجاز نیست.");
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
			JOptionPane.showMessageDialog(null,"شیفت برای دکتر موردنظر معتبر نیست.");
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
	    LocalDate today = LocalDate.now();
	    LocalTime now = LocalTime.now();

	    AppointmentDAO appointmentDAO = new AppointmentDAO();
	    ArrayList<Appointment> appointments = appointmentDAO.getAllAppointments();

	    boolean b = false;

	    for(int i = 0; i < appointments.size(); i++) {
	        Appointment a = appointments.get(i);

	        if(a.getDepartment().getDepartmentName().equals(spacialtyClinic.getDepartmentName())&& !a.getAppointmentStatus().equals("ویزیت شد.")&& ((a.getAppointmentDate().equals(today) && !a.getAppointmentTime().isBefore(now))|| a.getAppointmentDate().isAfter(today))) {
	            a.showAppointmentInformation();
	            JOptionPane.showMessageDialog(null, "------------------");
	            b = true;
	        }
	    }

	    if(!b) {
	        JOptionPane.showMessageDialog(null, "لیست انتظار خالی است.");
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
		
		for(int i=0; i<emergency.getPatientsList().size(); i++) {
			JOptionPane.showMessageDialog(null,emergency.getPatientsList().get(i).getName());
		}
		JOptionPane.showMessageDialog(null,"-----------------");
		JOptionPane.showMessageDialog(null,"بخش بستری:");
		
		for(int i=0; i<inPatientWard.getPatientsList().size(); i++) {
			JOptionPane.showMessageDialog(null,inPatientWard.getPatientsList().get(i).getName());
		}
		JOptionPane.showMessageDialog(null,"-----------------");
		JOptionPane.showMessageDialog(null,"کلینیک:");
		
		for(int i=0; i<spacialtyClinic.getPatientsList().size(); i++) {
			JOptionPane.showMessageDialog(null,spacialtyClinic.getPatientsList().get(i).getName());
		}
	}
	public void showAllDoctors() {
		JOptionPane.showMessageDialog(null,"بخش اورژانس:");
		
		for(int i=0; i<emergency.getDoctorsList().size(); i++) {
			JOptionPane.showMessageDialog(null,emergency.getDoctorsList().get(i).getName());
		}
		JOptionPane.showMessageDialog(null,"-----------------");
		JOptionPane.showMessageDialog(null,"بخش بستری:");
		
		for(int i=0; i<inPatientWard.getDoctorsList().size(); i++) {
			JOptionPane.showMessageDialog(null,inPatientWard.getDoctorsList().get(i).getName());
		}
		JOptionPane.showMessageDialog(null,"-----------------");
		JOptionPane.showMessageDialog(null,"کلینیک:");
		
		for(int i=0; i<spacialtyClinic.getDoctorsList().size(); i++) {
			JOptionPane.showMessageDialog(null,spacialtyClinic.getDoctorsList().get(i).getName());
		}
	}
	public void showTodayAdmissions() {
		LocalDate today=LocalDate.now();
		AppointmentDAO appointmentDAO= new AppointmentDAO();
		ArrayList<Appointment> appointments3= appointmentDAO.getAppointmentsByDate(today);
		String admissions="";
		
		for(int i=0; i<appointments3.size(); i++) {
			Appointment a=appointments3.get(i);
			
			if(a.getDepartment().getDepartmentName().equals(emergency.getDepartmentName())) {
				admissions+="اورژانس:\n"+"شماره نوبت: "+a.getAppointmentId()+"\n"+"نام بیمار: "+a.getPatient().getName()+"\n"+"نام دکتر: "+a.getDoctor().getName()+"\n"+
							"زمان نوبت: "+a.getAppointmentDate()+", "+a.getAppointmentTime()+"\n"+"وضعیت: "+a.getAppointmentStatus()+"\n"+"-------------\n";
			}
			
			if(a.getDepartment().getDepartmentName().equals(inPatientWard.getDepartmentName())) {
				admissions+="بستری:\n"+"شماره نوبت: "+a.getAppointmentId()+"\n"+"نام بیمار: "+a.getPatient().getName()+"\n"+"نام دکتر: "+a.getDoctor().getName()+"\n"+
							"زمان نوبت: "+a.getAppointmentDate()+", "+a.getAppointmentTime()+"\n"+"وضعیت: "+a.getAppointmentStatus()+"\n"+"-------------\n";
			}
		}
		
		if(admissions.equals("")) {
			admissions="امروز موردی برای پذیرش ثبت نشده است.";
		}
		
		JOptionPane.showMessageDialog(null,admissions);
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
		String shiftsList="";
		
		for(int i=0; i<shifts3.size(); i++) {
			Shift a=shifts3.get(i);
			
			if((emergency.getDoctorsList().contains(a.getDoctor()) || emergency.getDoctorsList().stream().anyMatch(d -> d.getId().equals(a.getDoctor().getId())))) {
				shiftsList+="بخش اورژانس\n"+"شیفت: "+a.getShiftName()+"\n"+"دکتر: "+a.getDoctor().getName()+"\n"+"تاریخ: "+a.getDate()+"\n"+
							"زمان شروع: "+a.getStartTime()+"\n"+"زمان پایان: "+a.getEndTime()+"\n"+".................\n";
			}
			
			if(spacialtyClinic.getDoctorsList().contains(a.getDoctor()) || spacialtyClinic.getDoctorsList().stream().anyMatch(d -> d.getId().equals(a.getDoctor().getId()))) {
				shiftsList+="بخش کلینیک\n"+"شیفت: "+a.getShiftName()+"\n"+"دکتر: "+a.getDoctor().getName()+"\n"+"تاریخ: "+a.getDate()+"\n"+
							"زمان شروع: "+a.getStartTime()+"\n"+"زمان پایان: "+a.getEndTime()+"\n"+".................\n";
			}
		}
		
		if(shiftsList.equals("")) {
			shiftsList="برای این تاریخ شیفت ثبت نشده است.";
		}
		
		JOptionPane.showMessageDialog(null,shiftsList);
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
			JOptionPane.showMessageDialog(null,"نوبتی برای امروز ثبت نشده است.");
		}
	}
	public void showDepartmentsBudget() {
		String departmentsBudget="";
		
		for(int i=0; i<departments.size(); i++) {
			departmentsBudget+="بخش: "+departments.get(i).getDepartmentName()+"\n"+"بودجه: "+departments.get(i).getBudget()+"\n"+"-----------------\n";
		}
		JOptionPane.showMessageDialog(null,departmentsBudget);
	}
	
	
	
}



