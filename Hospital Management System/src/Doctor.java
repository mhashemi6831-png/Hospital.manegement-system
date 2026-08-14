
public class Doctor extends Person {
	
	private String medicalLicenseNumber;
	String specialty;
	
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
		System.out.println("دکتر اطلاعات");
		System.out.println("نام:" +getName());
		System.out.println("سن:" +getAge());
		System.out.println("ملی کد:" +getId());
		System.out.println("تخصص:" +specialty);
		System.out.println("پزشکی نظام شماره:" +medicalLicenseNumber);
		System.out.println("تلفن شماره:" +getPhoneNumber());
		System.out.println("آدرس:" +getAddress());
	}
	public void showDoctorInformation() {
		System.out.println("دکتر اطلاعات");
		System.out.println("نام:" +getName());
		System.out.println("تخصص:" +specialty);
		System.out.println("پزشکی نظام شماره:" +medicalLicenseNumber);
		System.out.println("تلفن شماره:" +getPhoneNumber());
	}
	
	
}
