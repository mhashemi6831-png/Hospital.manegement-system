
public class Doctor extends Person {
	
	private String medicalLicenseNumber;
	private String specialty;
	private String workShift;
	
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
	public void setWorkShift(String workShift) {
		this.workShift=workShift;
	}
	
	public String getMedicalLicenseNumber() {
		return medicalLicenseNumber;
	}
		public String getSpecialty() {
		return specialty;
	}
	public String getWorkShift() {
		return workShift;
	}
	
	
	@Override
	public void showInformation(){
		System.out.println("دکتر اطلاعات:");
		System.out.println("نام:"+getName());
		System.out.println("سن:"+getAge());
		System.out.println("ملی کد:"+getid());
		System.out.println("پزشکی نظام شماره"+medicalLicenseNumber);
		System.out.println("تخصص:"+specialty);
		System.out.println("تلفن شماره:"+getPhoneNumber());
		System.out.println("آدرس:"+getAddress());
	}
	public void showWorkShift() {
		System.out.println("کاری شیفت:"+workShift);
	}
}
