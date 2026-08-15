import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.JOptionPane;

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
	
	
	public void addCost(String title, int cost) {
		costTitles.add(title);
		costs.add(cost);
		amount+=cost;
	}
	public void showBill() {
		JOptionPane.showMessageDialog(null,"حساب صورت شماره:"+billId);
		JOptionPane.showMessageDialog(null,"بیمار نام:"+patient.getName());
		JOptionPane.showMessageDialog(null,"بخش:"+department.getDepartmentName());
		JOptionPane.showMessageDialog(null,"نهایی مبلغ:"+amount);
		JOptionPane.showMessageDialog(null,"پرداخت وضعیت:"+paymentStatus);
	}
	public void showDetaileBill() {
		JOptionPane.showMessageDialog(null,"حساب صورت شماره:"+billId);
		JOptionPane.showMessageDialog(null,"بیمار نام:"+patient.getName());
		JOptionPane.showMessageDialog(null,":بخش"+department.getDepartmentName());
		JOptionPane.showMessageDialog(null," حساب صورت جزئیات:");
		JOptionPane.showMessageDialog(null,"پذیرش: "+baseCost);
		for (int i=0;i<costTitles.size();i++) {
			JOptionPane.showMessageDialog(null,costTitles.get(i)+ ": "+costs.get(i));
		}
		JOptionPane.showMessageDialog(null,"نهایی مبلغ:"+amount);
		JOptionPane.showMessageDialog(null,"پرداخت وضعیت:"+paymentStatus);
	}
	
}
