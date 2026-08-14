
public class Person {
	
	private String name;
	private String id;
	private int age;
	private String phoneNumber;
	private String address;
	
	public Person (String name, String id, int age, String phoneNumber, String address){
		this.name= name;
		this.id= id;
		this.age= age;
		this.phoneNumber= phoneNumber;
		this.address= address;
	}
	
	public void setName(String name) {
		this.name= name;
	}
	public void setId(String id) {
		this.id= id;
	}
	public void setAge(int age) {
		this.age= age;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber= phoneNumber;
	}
	public void setAddress(String address) {
		this.address= address;
	}
	
	public String getName() {
		return name;
	}
	public String getId() {
		return id;
	}
	public int getAge() {
		return age;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public String getAddress() {
		return address;
	}

	public void showInformation() {
		System.out.println("شخصی اطلاعات");
		System.out.println("خانوادگی نام و نام:" +name);
		System.out.println("ملی کد:" +id);
		System.out.println("سن:" +age);
		System.out.println("تماس شماره:" +phoneNumber);
		System.out.println("آدرس:" +address);
	}
	
}
