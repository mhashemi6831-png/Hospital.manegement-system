
public class Person {
	
	private String name;
	private int id;
	private int age;
	private int phoneNumber;
	private String address;
	
	Person (String name, int id, int age, int phoneNumber, String address){
		this.name=name;
		this.id=id;
		this.age=age;
		this.phoneNumber=phoneNumber;
		this.address=address;
	}
	
	public void SetName(String name){
		this.name=name;
	}
	public void Setid(int id){
		this.id=id;
	}
	public void SetAge(int age){
		this.age=age;
	}
	public void SetPhoneNumber(int phoneNumber){
		this.phoneNumber=phoneNumber;
	}
	public void SetAddress(String address){
		this.address=address;
	}
	
	public String getName(){
		return name;
	}
	public int getid(){
		return id;
	}
	public int getAge(){
		return age;
	}
	public int getPhoneNumber(){
		return phoneNumber;
	}
	public String getAddress(){
		return address;
	}
	
	
	public void showInformation() {
		System.out.println("مربوطه اطلاعات ");
	}
	
}
