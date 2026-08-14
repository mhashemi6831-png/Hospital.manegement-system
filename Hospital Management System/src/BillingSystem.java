import java.time.LocalDate;
import java.util.ArrayList;

public class BillingSystem {
	
	private int hospitalBudget=1000000;
	private int totalIncome;
	private int emergencyIncome;
	private int inPatientIncome;
	private int spacialtyIncome;
	
	private ArrayList <Bill> bills;
	
	public BillingSystem() {
		this.totalIncome=0;
		this.bills= new ArrayList<>();
	}
	
	
	public void setHospitalBudget(int hospitalBudget) {
		this.hospitalBudget= hospitalBudget;
	}
	public void setTotalIncome(int totalIncome) {
	    this.totalIncome =totalIncome;
	}
	public void setEmergencyIncome(int emergencyIncome) {
	    this.emergencyIncome =emergencyIncome;
	}
	public void setInPatientIncome(int inPatientIncome) {
	    this.inPatientIncome =inPatientIncome;
	}
	public void setSpacialtyIncome(int spacialtyIncome) {
	    this.spacialtyIncome =spacialtyIncome;
	}
	
	public int getTotalIncome() {
		return totalIncome;
	}
	public int getHospitalBudget() {
		return hospitalBudget;
	}
	public int getEmergencyIncome() {
		return emergencyIncome;
	}
	public int getInPatientIncome() {
		return inPatientIncome;
	}
	public int getSpacialtyIncome() {
		return spacialtyIncome;
	}
	public ArrayList<Bill> getBills(){
		return bills;
	}
	
	public void addIncome(Bill bill) {
		totalIncome+=bill.getAmount();
		hospitalBudget+=bill.getAmount();
	}
	public void showTotalIncome() {
		System.out.println("کل درآمد:"+totalIncome);
	}
	public void showBudget() {
		System.out.println("بیمارستان بودجه:" +hospitalBudget);
	}
	public void showDepartmentsIncome() {
		System.out.println("بخش اورژانس:" +emergencyIncome);
		System.out.println("بخش بستری:" +inPatientIncome);
		System.out.println("بخش کلینیک:" +spacialtyIncome);
	}
	public void addBill(Bill bill) {
		bill.addBill(bill);
	}
	public void addEmergencyIncome(Bill bill) {
		emergencyIncome+=bill.getAmount();
	}
	public void addInPatientWardIncome(Bill bill) {
		inPatientIncome+=bill.getAmount();
	}
	public void addSpacialtyIncome(Bill bill) {
		spacialtyIncome+=bill.getAmount();
	}
	public void addDepartmentReward(Department department)  {
		int reward=500000;
		
		if(hospitalBudget>(reward+100000)) {
			hospitalBudget-=reward;
			department.addBudget(reward);
			return;
		}
		System.out.println("باشد نمی کافی بودجه.");
	}
	public void showUnpaidBills() {
		
		for(int i=0; i<bills.size(); i++) {
			Bill a=bills.get(i);
			if(a.getPaymentDay()==null) {
				a.showBill();
				System.out.println("---------------");
			}
		}
	}
	public void showTodayPaidBills() {
		LocalDate today= LocalDate.now();
		
		for(int i=0;i<bills.size(); i++) {
			Bill a=bills.get(i);
			
			if(a.getPaymentDay().equals(today)) {
				a.showBill();
				System.out.println("---------------");
			}
		}
	}
	
}
