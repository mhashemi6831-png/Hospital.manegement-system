
import javax.swing.*;


public class Main {

	public static void main(String[] args) {

		Hospital hospital = new Hospital();
		String username = JOptionPane.showInputDialog(null,"نام کاربری:");
		String password = JOptionPane.showInputDialog(null,"رمز عبور:");
		
		if(username !=null && password!=null && username.equals("") && password.equals("")) {
            boolean running = true;
            
            while(running) {
                String menu ="سیستم مدیریت بیمارستان\n\n"+"1. پذیرش\n"+"2. ترخیص\n"+"3. مدیریت نوبت‌ها\n"+"4. مدیریت بخش ها و اطلاعات\n"+ "5. امور مالی\n"+"6. خروج\n\n"+"شماره گزینه را وارد کنید:";
                String choice = JOptionPane.showInputDialog(null,menu,"منوی اصلی",JOptionPane.PLAIN_MESSAGE);
                
                if(choice ==null) {
                	running = false;
                	continue;
                }
                
                switch(choice) {
                
                case"1":
                	String admissionChoice= JOptionPane.showInputDialog(null,"پذیرش\n\n"+"1. پذیرش اورژانس\n"+"2. پذیرش بخش\n"+"3. ثبت نوبت\n"+"4. بازگشت\n\n"+"شماره گزینه را وارد کنید:","پذیرش",JOptionPane.PLAIN_MESSAGE);
                	
                	if(admissionChoice == null) {
                        break;
                    }

                    switch(admissionChoice) {
                    case"1":JOptionPane.showMessageDialog(null,"پذیرش اورژانس");
                    break;
                    
                    case"2":JOptionPane.showMessageDialog(null,"پذیرش بخش");
                    break;
                    
                    case"3":JOptionPane.showMessageDialog(null,"ثبت نوبت");
                    break;
                    
                    case"4":
                    break;
                    
                    default:JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                    break;
                    }
                    
                    break;      
                    
                    /////
                    
                case"2":
                	String dischargeChoice= JOptionPane.showInputDialog(null,"ترخیص\n\n"+"1. ترخیص بیمار از اورژانس\n"+"2. ترخیص بیمار از بخش\n"+"3. بازگشت\n\n"+"شماره گزینه را وارد کنید:","ترخیص",JOptionPane.PLAIN_MESSAGE);
                	
                	if(dischargeChoice == null) {
                		break;
                	}
                	switch (dischargeChoice) {
                	case"1":JOptionPane.showMessageDialog(null,"ترخیص بیمار از اورژانس");
                	break;
                	
                	case"2":JOptionPane.showMessageDialog(null,"ترخیص بیمار از بخش");
                	break;
                	
                	case"3":
                	break;
                	
                	default:JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                	break;
                    }
                	
                	break;
                	
                	////
                	
                case"3":String appointmentChoice= JOptionPane.showInputDialog(null,"مدیریت نوبت‌ها\n\n"+"1. ثبت نوبت\n"+"2. جستجوی نوبت با شناسه\n"+"3. نمایش لیست انتظار\n"+"4. نمایش نوبت‌های امروز\n"+"5. نمایش نوبت‌های دکتر\n"+"6. تکمیل نوبت\n\n"+"7. بازگشت\n\n"+"شماره گزینه را وارد کنید:","مدیریت نوبت‌ها",JOptionPane.PLAIN_MESSAGE);
                
                	if(appointmentChoice == null) {
                	break;
                	}
                
                switch(appointmentChoice) {
                
                	case "1":JOptionPane.showMessageDialog(null,"ثبت نوبت");
                	break;
                	
                	case"2":JOptionPane.showMessageDialog(null,"جستجوی نوبت با شناسه");
                	break;
                	
                	case"3":JOptionPane.showMessageDialog(null,"نمایش لیست انتظار");
                	break;
                	
                	case "4":JOptionPane.showMessageDialog(null,"نمایش نوبت‌های امروز");
                	break;
                	
                	case"5":JOptionPane.showMessageDialog(null,"نمایش نوبت‌های دکتر");
                	break;
                	
                	case"6":JOptionPane.showMessageDialog(null,"تکمیل نوبت");
                	break;
                	
                	case"7":JOptionPane.showMessageDialog(null,"بازگشت");
                	break;
                	
                	default:JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                	break;
                    }
                break;
                
                ///
                
                case"4":String managementChoic= JOptionPane.showInputDialog(null,"مدیریت بخش‌ها و اطلاعات\n\n"+"1. مدیریت شیفت‌ها\n"+"2. اطلاعات بخش‌ها\n"+"3. اطلاعات پزشکان\n"+"4. اطلاعات بیماران\n"+"5. بازگشت\n\n"+"شماره گزینه را وارد کنید:","مدیریت بخش‌ها و اطلاعات",JOptionPane.PLAIN_MESSAGE);
                	if(managementChoic== null) {
                		break;
                	}
                	
                	switch(managementChoic) {
                	
                	case"1":JOptionPane.showMessageDialog(null," مدیریت شیفت‌ها");
                	break;
                	
                	case"2":JOptionPane.showMessageDialog(null,"اطلاعات بخش ها");
                	break;
                	
                	case"3":JOptionPane.showMessageDialog(null,"اطلاعات پزشکان");
                	break;
                	
                	case"4":JOptionPane.showMessageDialog(null,"اطلاعات بیماران");
                	break;
                	
                	case"5":
                	break;
                	
                	default:JOptionPane.showMessageDialog(null, "گزینه معتبر است.");
                	break;
                	}
                break;
                
                ///
                
                case"5":String financialChoice= JOptionPane.showInputDialog(null,"امور مالی\n\n"+"1. ثبت پرداخت صورتحساب\n"+"2. نمایش صورتحساب\n"+"3. گزارش درآمد\n"+"4. نمایش بودجه بیمارستان\n"+"5. نمایش بودجه بخش‌ها\n"+"6. بازگشت\n\n"+"شماره گزینه را وارد کنید:","امور مالی",JOptionPane.PLAIN_MESSAGE);
                
                    if(financialChoice== null) {
                        break;
                    }
                    
                    switch (financialChoice) {
                    	case"1":JOptionPane.showMessageDialog(null,"ثبت پرداخت صورتحساب");
                    	break;
                    	
                    	case"2":JOptionPane.showMessageDialog(null,"نمایش صورتحساب");
                    	break;
                    	
                        case"3":JOptionPane.showMessageDialog(null,"گزارش درآمد");
                        break;
                        
                        case"4":JOptionPane.showMessageDialog(null,"نمایش بودجه بیمارستان");
                        break;
                        
                        case"5":JOptionPane.showMessageDialog(null,"نمایش بودجه بخش‌ها");
                        break;
                        
                        case"6":
                        break;
                        
                        default:JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                        break;
                    }
                break;
                
                ///
                
                case"6":
                	running= false;
                break;
                
                default:JOptionPane.showMessageDialog(null, "گزینه نامعتبر است.");
                }
            }
            
		} else {
			JOptionPane.showMessageDialog(null,"نام کاربری یا رمز عبور اشتباه است.");
		}
	}
}
