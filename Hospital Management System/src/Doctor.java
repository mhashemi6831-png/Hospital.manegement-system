import javax.swing.JOptionPane;

public class Doctor extends Person {
	
	private String medicalLicenseNumber;
	private String specialty;
	
	public Doctor (String name, String id, int age, String phoneNumber, String address,String medicalLicenseNumber,String specialty){
		super(name,id,age,phoneNumber,address);
		this.medicalLicenseNumber=medicalLicenseNumber;
		this.specialty=specialty;
	}
	
	
	public void setMedicalLicenseNumber(String medicalLicenseNumber) {
		this.medicalLicenseNumber=medicalLicenseNumber;
	}
		public void setSpecialty(String specialty) {
		this.specialty=specialty;
	}
	
	public String getMedicalLicenseNumber() {
		return medicalLicenseNumber;
	}
		public String getSpecialty() {
		return specialty;
	}
		
	
	@Override
	public void showInformation(){
		JOptionPane.showMessageDialog(null,"دکتر اطلاعات");
		JOptionPane.showMessageDialog(null,"نام:" +getName());
		JOptionPane.showMessageDialog(null,"سن:" +getAge());
		JOptionPane.showMessageDialog(null,"ملی کد:" +getId());
		JOptionPane.showMessageDialog(null,"تخصص:" +specialty);
		JOptionPane.showMessageDialog(null,"پزشکی نظام شماره:" +medicalLicenseNumber);
		JOptionPane.showMessageDialog(null,"تلفن شماره:" +getPhoneNumber());
		JOptionPane.showMessageDialog(null,"آدرس:" +getAddress());
	}
	public void showDoctorInformation() {
		JOptionPane.showMessageDialog(null,"دکتر اطلاعات");
		JOptionPane.showMessageDialog(null,"نام:" +getName());
		JOptionPane.showMessageDialog(null,"تخصص:" +specialty);
		JOptionPane.showMessageDialog(null,"پزشکی نظام شماره:" +medicalLicenseNumber);
		JOptionPane.showMessageDialog(null,"تلفن شماره:" +getPhoneNumber());
	}
	
	
}
