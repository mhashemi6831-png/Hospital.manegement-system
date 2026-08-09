import java.util.ArrayList;

public class Hospital {
	
	private  ArrayList<Department> departments;
	
	
	public Hospital() {
		this.departments= new ArrayList<>();
		
		Department emergency = new Department ("Emergency", 50);
		Department spacialtyClinic = new Department ("Spacialty Clinic",50 );
		Department inPatientWard = new Department ("In Patient Ward", 100);
		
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
	
	
	public ArrayList<Department> getDepartments(){
		return departments;
	}
	
	public void addDepartment(Department department) {
		departments.add(department);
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
}
