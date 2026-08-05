
public class Patient extends Person {

	private int patientid;
	private String bloodtype;
	private String currentCondition;
	private String medicalInformation;
	private int emergencyPhoneNumber;
	
	public Patient(String name, int id, int age, int phoneNumber, String address,int patientid, String bloodtype, String currentCondition, String medicalInformation,int emergencyPhoneNumber) {
		super (name, id, age,phoneNumber,address);
		this.patientid=patientid;
		this.bloodtype=bloodtype;
		this.currentCondition=currentCondition;
		this.medicalInformation=medicalInformation;
		this.emergencyPhoneNumber=emergencyPhoneNumber;
	}
	
	public void setPatientid(int patientid) {
		this.patientid=patientid;
	}
	public void setBloodtype(String bloodtype) {
		this.bloodtype=bloodtype;
	}
	public void setCurrentCondition(String currentCondition) {
		this.currentCondition=currentCondition;
	}
	public void setMedicalInformation(String medicalInformation){
		this.medicalInformation=medicalInformation;
	}
	public void setEmergencyPhoneNumber(int emergencyPhoneNumber) {
		this.emergencyPhoneNumber=emergencyPhoneNumber;
	}
	
	public int getPatientid() {
		return patientid;
	}
	public String getBloodtype() {
		return bloodtype;
	}
	public String getCurrentCondition() {
		return currentCondition;
	}
	public String getMedicalInformation(){
		return medicalInformation;
	}
	public int getEmergencyPhoneNumber() {
		return emergencyPhoneNumber;
	}
	
	
	@Override
	public void showInformation(){
		System.out.println("بیمار اطلاعات:");
		System.out.println("نام:"+getName());
		System.out.println("سن:"+getAge());
		System.out.println("ملی کد:"+getid());
		System.out.println("بیمار: شماره"+patientid);
		System.out.println("خونی گروه:"+bloodtype);
		System.out.println("پزشکی اطلاعات:"+medicalInformation);
		System.out.println("تلفن شماره:"+getPhoneNumber());
		System.out.println("آدرس:"+getAddress());
		System.out.println("اضطراری شماره:"+emergencyPhoneNumber);
	}
	public void showMedicalInformation() {
		System.out.println("بیمار اطلاعات:");
		System.out.println("نام:"+getName());
		System.out.println("سن:"+getAge());
		System.out.println("بیمار: شماره"+patientid);
		System.out.println("خونی گروه:"+bloodtype);
		System.out.println("پزشکی اطلاعات:"+medicalInformation);
	}
	
}
