
public class Patient extends Person {

	private String patientId;
	private String bloodType;
	private String currentCondition;
	private String medicalInformation;
	private String emergencyPhoneNumber;
	private static int nextId=1;
	
	public Patient(String name, String id, int age, String phoneNumber, String address, String bloodType, String currentCondition, String medicalInformation,String emergencyPhoneNumber) {
		super (name, id, age,phoneNumber,address);
		this.patientId= "P"+String.format("%03d", nextId++);
		this.bloodType= bloodType;
		this.currentCondition= currentCondition;
		this.medicalInformation= medicalInformation;
		this.emergencyPhoneNumber= emergencyPhoneNumber;
	}
	
	
	public void setPatientId(String patientId) {
		this.patientId=patientId;
	}
	public void setBloodType(String bloodType) {
		this.bloodType=bloodType;
	}
	public void setCurrentCondition(String currentCondition) {
		this.currentCondition=currentCondition;
	}
	public void setMedicalInformation(String medicalInformation){
		this.medicalInformation=medicalInformation;
	}
	public void setEmergencyPhoneNumber(String emergencyPhoneNumber) {
		this.emergencyPhoneNumber=emergencyPhoneNumber;
	}
	
	public String getPatientId() {
		return patientId;
	}
	public String getBloodType() {
		return bloodType;
	}
	public String getCurrentCondition() {
		return currentCondition;
	}
	public String getMedicalInformation(){
		return medicalInformation;
	}
	public String getEmergencyPhoneNumber() {
		return emergencyPhoneNumber;
	}
	
	
	@Override
	public void showInformation(){
		System.out.println("بیمار اطلاعات:");
		System.out.println("نام:"+getName());
		System.out.println("سن:"+getAge());
		System.out.println("ملی کد:"+getId());
		System.out.println("بیمار: شماره"+patientId);
		System.out.println("خونی گروه:"+bloodType);
		System.out.println("پزشکی اطلاعات:"+medicalInformation);
		System.out.println("تلفن شماره:"+getPhoneNumber());
		System.out.println("آدرس:"+getAddress());
		System.out.println("اضطراری شماره:"+emergencyPhoneNumber);
	}
	public void showMedicalInformation() {
		System.out.println("بیمار اطلاعات:");
		System.out.println("نام:"+getName());
		System.out.println("سن:"+getAge());
		System.out.println("بیمار: شماره"+patientId);
		System.out.println("خونی گروه:"+bloodType);
		System.out.println("پزشکی اطلاعات:"+medicalInformation);
		System.out.println("شرح حال:" +currentCondition);
	}
	public void showContactInformation() {
		System.out.println("اطلاعات تماس");
		System.out.println("شماره تماس:" +getPhoneNumber());
		System.out.println("شماره تماس اضطراری:" +emergencyPhoneNumber);
	}
	public static void setNextId(int nextId) {
	    Patient.nextId = nextId;
	}
	
}
