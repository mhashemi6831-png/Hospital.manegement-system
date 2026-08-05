
public class Doctor extends Person {
	
	private int medicalLicenseNumber;
	private String department;
	private String specialty;
	private String workShift;
	
	public Doctor (String name, int id, int age, int phoneNumber, String address,int medicalLicenseNumber,String department,String specialty, String workShift ){
		super(name,id,age,phoneNumber,address);
		this.medicalLicenseNumber=medicalLicenseNumber;
		this.department=department;
		this.specialty=specialty;
		this.workShift=workShift;
	}

	
	public void setMedicalLicenseNumber(int medicalLicenseNumber) {
		this.medicalLicenseNumber=medicalLicenseNumber;
	}
	public void setDepartment(String department) {
		this.department=department;
	}
	public void setSpecialty(String specialty) {
		this.specialty=specialty;
	}
	public void setWorkShift(String workShift) {
		this.workShift=workShift;
	}
	
	public int getMedicalLicenseNumber() {
		return medicalLicenseNumber;
	}
	public String getDepartment() {
		return department;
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
		System.out.println("بخش:"+department);
		System.out.println("تلفن شماره:"+getPhoneNumber());
		System.out.println("آدرس:"+getAddress());
	}
	public void showWorkShift() {
		System.out.println("کاری شیفت:"+workShift);
	}
}
