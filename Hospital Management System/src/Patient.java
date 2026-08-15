import javax.swing.JOptionPane;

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
	public static void setNextId(int nextId) {
	    Patient.nextId = nextId;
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
		JOptionPane.showMessageDialog(null,"اطلاعات بیمار\n"+"نام: "+getName()+"\n"+"سن: "+getAge()+"\n"+"کد ملی: "+getId()+"\n"+"شماره بیمار: "+patientId+"\n"+"گروه خونی: "+bloodType+
				                      "\n"+"اطلاعات پزشکی: "+medicalInformation+"\n"+"شماره تلفن: "+getPhoneNumber()+"\n"+"آدرس: "+getAddress()+"\n"+"شماره تماس اضطراری: "+emergencyPhoneNumber);
	}
	public void showMedicalInformation() {
		JOptionPane.showMessageDialog(null,"اطلاعات بیمار\n"+"نام: "+getName()+"\n"+"سن: "+getAge()+"\n"+"شماره بیمار: "+patientId+"\n"+
			                          	"گروه خونی: "+bloodType+"\n"+"اطلاعات پزشکی: "+medicalInformation+"\n"+"شرح حال: " +currentCondition);
	}
	public void showContactInformation() {
		JOptionPane.showMessageDialog(null,"اطلاعات تماس\n"+"شماره تماس: " +getPhoneNumber()+"\n"+"شماره تماس اضطراری: " +emergencyPhoneNumber);
	}
	
	
}
