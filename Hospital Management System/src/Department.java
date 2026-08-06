
public class Department {

	private String departmentName;
	private int capacity;
	private int currentPatients;

	public Department (String departmentName,int capacity) {
		this.departmentName =departmentName;
		this.capacity=capacity;
	}
	
	public String getDepartmentName() {
		return departmentName;
	}
	public int getCapacity() {
		return capacity;
	}
	public int getCurrentPatients() {
		return currentPatients;
	}
	
	public void showDepartmentInformation() {
		int availableCapacity= capacity - currentPatients;
		System.out.println("بخش:"+departmentName);
		System.out.println("ظرفیت:"+capacity);
		System.out.println("بیماران تعداد:"+currentPatients );
		System.out.println("مانده باقی ظرفیت:"+availableCapacity);
	}
	
	
}
