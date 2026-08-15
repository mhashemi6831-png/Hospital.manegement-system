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
		JOptionPane.showMessageDialog(null,"اطلاعات دکتر:\n"+"نام: " +getName()+"\n"+"سن: " +getAge()+"\n"+"کد ملی: " +getId()+"\n"+
				                    "تخصص: " +specialty+"\n"+"شماره نظام پزشکی: " +medicalLicenseNumber+"\n"+"شماره تلفن: " +getPhoneNumber()+"\n"+"آدرس: " +getAddress());
	}
	public void showDoctorInformation() {
		JOptionPane.showMessageDialog(null,"اطلاعات دکتر\n"+"نام: " +getName()+"\n"+"تخصص: " +specialty+"\n"+"شماره نظام پزشکی: " +medicalLicenseNumber+"\n"+"شماره تلفن: " +getPhoneNumber());
	}
	
	
}
