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
		JOptionPane.showMessageDialog(null,"بیمار اطلاعات");
		JOptionPane.showMessageDialog(null,"نام:"+getName());
		JOptionPane.showMessageDialog(null,"سن:"+getAge());
		JOptionPane.showMessageDialog(null,"ملی کد:"+getId());
		JOptionPane.showMessageDialog(null,"بیمار شماره:"+patientId);
		JOptionPane.showMessageDialog(null,"خونی گروه:"+bloodType);
		JOptionPane.showMessageDialog(null,"پزشکی اطلاعات:"+medicalInformation);
		JOptionPane.showMessageDialog(null,"تلفن شماره:"+getPhoneNumber());
		JOptionPane.showMessageDialog(null,"آدرس:"+getAddress());
		JOptionPane.showMessageDialog(null,"اضطراری شماره:"+emergencyPhoneNumber);
	}
	public void showMedicalInformation() {
		JOptionPane.showMessageDialog(null,"بیمار اطلاعات");
		JOptionPane.showMessageDialog(null,"نام:"+getName());
		JOptionPane.showMessageDialog(null,"سن:"+getAge());
		JOptionPane.showMessageDialog(null,"بیمار شماره:"+patientId);
		JOptionPane.showMessageDialog(null,"خونی گروه:"+bloodType);
		JOptionPane.showMessageDialog(null,"پزشکی اطلاعات:"+medicalInformation);
		JOptionPane.showMessageDialog(null,"شرح حال:" +currentCondition);
	}
	public void showContactInformation() {
		JOptionPane.showMessageDialog(null,"تماس اطلاعات");
		JOptionPane.showMessageDialog(null,"تماس شماره:" +getPhoneNumber());
		JOptionPane.showMessageDialog(null,"اضطراری تماس شماره:" +emergencyPhoneNumber);
	}
	
	
}
