import java.time.LocalDate;
import java.util.ArrayList;

public class Bill {
	
	private String billId;
	private static int nextid=1;
	private Patient patient;
	private int amount;
	private String paymentStatus;
	private final int baseCost=100000;
	private Department department;
	private LocalDate paymentDay;
	
	private ArrayList<String> costTitles;
	private ArrayList<Integer> costs;
	
	
	public Bill (Patient patient,Department department) {
		this.billId="B" +String.format("%03d", nextid++);
		this.patient=patient;
		this.department= department;
		this.amount=baseCost;
		this.paymentStatus="نشده پرداخت.";
		this.costTitles= new ArrayList<>();
		this.costs= new ArrayList<>();
	}
	
	
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus=paymentStatus;
	}
	public void setBillId(String billId) {
		this.billId=billId;
	}
	public static void setNextid(int nextid) {
		Bill.nextid=nextid;
	}
	public void setPaymentDay(LocalDate paymentDay) {
		this.paymentDay=paymentDay;
	}
	public void setAmount(int amount) {
		this.amount= amount;
	}
	
	public Patient getPatient() {
		return patient;
	}
	public Department getDepartment() {
		return department;
	}
	public int getAmount() {
		return amount;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public LocalDate getPaymentDay() {
		return paymentDay;
	}
	public String getBillId() {
		return billId;
	}
	
	public void addBill(Bill bill) {
		bill.addBill(bill);
	}
	public void addCost(String title, int cost) {
		costTitles.add(title);
		costs.add(cost);
		amount+=cost;
	}
	public void showBill() {
		System.out.println("حساب صورت شماره:"+billId);
		System.out.println("بیمار نام:"+patient.getName());
		System.out.println("بخش:"+department.getDepartmentName());
		System.out.println("نهایی مبلغ:"+amount);
		System.out.println("پرداخت وضعیت:"+paymentStatus);
	}
	public void showDetaileBill() {
		System.out.println("حساب صورت شماره:"+billId);
		System.out.println("بیمار نام:"+patient.getName());
		System.out.println(":بخش"+department.getDepartmentName());
		System.out.println(" حساب صورت جزئیات:");
		System.out.println("پذیرش: "+baseCost);
		for (int i=0;i<costTitles.size();i++) {
			System.out.println(costTitles.get(i)+ ": "+costs.get(i));
		}
		System.out.println("نهایی مبلغ:"+amount);
		System.out.println("پرداخت وضعیت:"+paymentStatus);
	}
	
}
