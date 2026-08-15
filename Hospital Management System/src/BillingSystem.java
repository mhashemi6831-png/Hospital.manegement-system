import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.JOptionPane;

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
	
	public void setDepartments(Department emergency, Department inPatientWard, Department spacailtyClinic) {
		this.emergency=emergency;
		this.inPatientWard=inPatientWard;
		this.spacialtyClinic=spacailtyClinic;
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
		JOptionPane.showMessageDialog(null,"کل درآمد:"+totalIncome);
	}
	public void showBudget() {
		JOptionPane.showMessageDialog(null,"بیمارستان بودجه:" +hospitalBudget);
	}
	public void showDepartmentsIncome() {
		JOptionPane.showMessageDialog(null,"درآمد بخش‌ها\n"+"بخش اورژانس: " +emergencyIncome+"\n"+"بخش بستری: " +inPatientIncome+"\n"+"بخش کلینیک: " +spacialtyIncome);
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
		JOptionPane.showMessageDialog(null,"بودجه کافس نمی باشد.");
	}
	public void showUnpaidBills() {
		
		for(int i=0; i<bills.size(); i++) {
			Bill a=bills.get(i);
			if(a.getPaymentDay()==null) {
				a.showBill();
				JOptionPane.showMessageDialog(null,"---------------");
			}
		}
	}
	public void showTodayPaidBills() {
		LocalDate today= LocalDate.now();
		
		for(int i=0;i<bills.size(); i++) {
			Bill a=bills.get(i);
			
			if(a.getPaymentDay()!=null && a.getPaymentDay().equals(today)) {
				a.showBill();
				JOptionPane.showMessageDialog(null,"---------------");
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
			JOptionPane.showMessageDialog(null,"صورتحساب موردنظر قبلاً پرداخت شده است.");
			return;
		}
		bill.setPaymentStatus("شد پرداخت.");
		bill.setPaymentDay(LocalDate.now());
		addIncome(bill);
		addDepartmentIncome(bill);
		bill.getDepartment().addBudget(bill.getAmount());
		BillDAO billDAO= new BillDAO();
		billDAO.updateBillPayment(bill);
		
	}
	public void showDailyIncome(LocalDate date) {
		JOptionPane.showMessageDialog(null,"درآمد روز" +date+ ": " +getDailyIncome(date));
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
		if(bill.getDepartment().getDepartmentName().equals(emergency.getDepartmentName())) {
			addEmergencyIncome(bill);
		}
		else if(bill.getDepartment().getDepartmentName().equals(spacialtyClinic.getDepartmentName())) {
			addSpacialtyIncome(bill);
		}
		else if(bill.getDepartment().getDepartmentName().equals(inPatientWard.getDepartmentName())) {
			addInPatientWardIncome(bill);
		}
	}
	public void addDepartmentCost(Bill bill) {
		if(bill.getDepartment().getDepartmentName().equals(inPatientWard.getDepartmentName())) {
			bill.addCost("اتاق:", 400000);
			bill.addCost("دارو:", 500000);
			bill.addCost("تغذیه:", 500000);
			bill.addCost("خدمات سایر:", 300000);
		}else if(bill.getDepartment().getDepartmentName().equals(emergency.getDepartmentName())) {
			bill.addCost("اورژانسی خدمات:", 500000);
			bill.addCost("دارو:",400000 );
		}else if(bill.getDepartment().getDepartmentName().equals(spacialtyClinic.getDepartmentName())) {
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
