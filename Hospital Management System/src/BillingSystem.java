import java.time.LocalDate;
import java.util.ArrayList;

public class BillingSystem {
	
	private int hospitalBudget=1000000;
	private int totalIncome;
	private int emergencyIncome;
	private int inPatientIncome;
	private int spacialtyIncome;
	private Department emergency;
	private Department inPatientWard;
	private Department spacialtyClinic;
	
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
		return new ArrayList<> (bills);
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
		bills.add(bill);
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
	public void showPatientBill(Patient patient) {
		
		for(int i=0; i<getBills().size(); i++) {
			Bill a=getBills().get(i);
			
			if(a.getPatient().getPatientId().equals(patient.getPatientId())) {
				a.showBill();
			}
		}
	}
	public void payBill(Bill bill) {
		if(bill.getPaymentStatus().equals("شد پرداخت.")) {
			System.out.println("است شده پرداخت موردنظر حساب صورت.");
			return;
		}
		bill.setPaymentStatus("شد پرداخت.");
		bill.setPaymentDay(LocalDate.now());
		addIncome(bill);
		addDepartmentIncome(bill);
		bill.getDepartment().addBudget(bill.getAmount());
		BillDAO billDAO= new BillDAO();
		billDAO.addBill(bill);
	}
	public void showDailyIncome(LocalDate date) {
		System.out.println("درآمد روز" +date+ ": " +getDailyIncome(date));
	}
	public int getDailyIncome(LocalDate date) {
		int dailyIncome=0;
		
		for(int i=0; i<bills.size(); i++) {
			Bill a= bills.get(i);
			
			if(a.getPaymentStatus().equals("شد پرداخت.") && a.getPaymentDay()!=null && a.getPaymentDay().equals(date)) {
				dailyIncome+=a.getAmount();
			}
		}
		return dailyIncome;
	}
	public void addDepartmentIncome(Bill bill) {
		if(bill.getDepartment()==emergency) {
			addEmergencyIncome(bill);
		}
		else if(bill.getDepartment()==spacialtyClinic) {
			addSpacialtyIncome(bill);
		}
		else if(bill.getDepartment()==inPatientWard) {
			addInPatientWardIncome(bill);
		}
	}
	public void addDepartmentCost(Bill bill) {
		if(bill.getDepartment()==inPatientWard) {
			bill.addCost("اتاق:", 400000);
			bill.addCost("دارو:", 500000);
			bill.addCost("تغذیه:", 500000);
			bill.addCost("خدمات سایر:", 300000);
		}else if(bill.getDepartment()==emergency) {
			bill.addCost("اورژانسی خدمات:", 500000);
			bill.addCost("دارو:",400000 );
		}else if(bill.getDepartment()==spacialtyClinic) {
			bill.addCost("ویزیت", 400000);
		}
	}
	public Bill createBill(Patient patient, Department department) {
		Bill bill= new Bill (patient, department);
		addDepartmentCost(bill);
		addBill(bill);
		BillDAO billDAO= new BillDAO();
		billDAO.addBill(bill);
		return bill;
	}
	public void laodBills() {
		BillDAO billDAO= new BillDAO();
		ArrayList<Bill> loadBills= billDAO.getBills();
		
		for(int i=0; i<loadBills.size(); i++) {
			bills.add(loadBills.get(i));
		}
	}
	
	
	
}
