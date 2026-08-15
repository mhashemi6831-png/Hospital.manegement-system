
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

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
                    case"1":
                        PatientDAO patientDAO= new PatientDAO();
                        DoctorDAO doctorDAO= new DoctorDAO();
                        String name= JOptionPane.showInputDialog(null, "نام بیمار:");
                        
                        if(name==null) {
                            break;
                        }
                        String id=JOptionPane.showInputDialog(null, "کد ملی بیمار:");
                        
                        if (id==null) {
                            break;
                        }
                        String ageInput=JOptionPane.showInputDialog(null, "سن بیمار:");
                        
                        if(ageInput== null) {
                            break;
                        }
                        int age;
                        try{
                        	age= Integer.parseInt(ageInput);
                        }catch(NumberFormatException e) {
                        	JOptionPane.showInputDialog(null, "سن باید به صورت عدد وارد شود.");
                        	break;
                        }
                        String phoneNumber= JOptionPane.showInputDialog(null, "شماره تلفن بیمار:");
                        
                        if(phoneNumber==null) {
                            break;
                        }
                        String address= JOptionPane.showInputDialog(null,"آدرس بیمار:");
                        
                        if(address==null) {
                            break;
                        }
                        String bloodType= JOptionPane.showInputDialog(null,"گروه خونی بیمار:");
                        
                        if(bloodType== null) {
                            break;
                        }
                        String currentCondition= JOptionPane.showInputDialog(null,"وضعیت فعلی بیمار:");
                        
                        if(currentCondition==null) {
                            break;
                        }
                        String medicalInformation=JOptionPane.showInputDialog(null,"اطلاعات پزشکی بیمار:");
                        
                        if(medicalInformation== null) {
                            break;
                        }
                        String emergencyPhoneNumber =JOptionPane.showInputDialog(null,"شماره تماس اضطراری:");
                        
                        if (emergencyPhoneNumber == null) {
                            break;
                        }
                        Patient patient = new Patient(name,id,age,phoneNumber,address,bloodType,currentCondition,medicalInformation,emergencyPhoneNumber);
                        ArrayList<Doctor> doctors= doctorDAO.getAllDoctors();
                        String[] doctorOptions= new String[doctors.size()];
                        
                        for (int i= 0; i<doctors.size(); i++) {
                            doctorOptions[i] =doctors.get(i).getMedicalLicenseNumber()+" - "+doctors.get(i).getName();
                        }
                        String selectedDoctor= (String)JOptionPane.showInputDialog(null,"دکتر را انتخاب کنید:","پذیرش اورژانس",JOptionPane.PLAIN_MESSAGE,null,doctorOptions,doctorOptions.length > 0 ? doctorOptions[0] : null);
                        
                        if(selectedDoctor==null) {
                            break;
                        }
                        Doctor doctor= null;
                        
                        for(int i= 0; i< doctors.size(); i++) {
                            if(doctorOptions[i].equals(selectedDoctor)) {
                                doctor= doctors.get(i);
                                break;
                            }
                        }
                        boolean patientAdd= patientDAO.addPatient(patient);

                        if(!patientAdd) {
                            JOptionPane.showMessageDialog(null,"ثبت بیمار در سیستم انجام نشد.");
                            break;
                        }
                        hospital.emergency(patient, doctor);
                        break;
                        ///////////////////////
                    case"2":
                        PatientDAO patientDAO1= new PatientDAO();
                        DoctorDAO doctorDAO1= new DoctorDAO();
                        String name1=JOptionPane.showInputDialog(null,"نام بیمار:");
                        
                        if(name1==null) {
                            break;
                        }
                        String id1=JOptionPane.showInputDialog(null,"کد ملی بیمار:");
                        
                        if(id1==null) {
                            break;
                        }
                        String ageInput1=JOptionPane.showInputDialog(null,"سن بیمار:");
                        
                        if(ageInput1==null) {
                            break;
                        }
                        int age1;
                        try {
                            age1=Integer.parseInt(ageInput1);
                        } catch(NumberFormatException e) {
                            JOptionPane.showMessageDialog(null,"سن باید به صورت عدد وارد شود.");
                            break;
                        }
                        String phoneNumber1=JOptionPane.showInputDialog(null,"شماره تلفن بیمار:");
                        
                        if(phoneNumber1==null) {
                            break;
                        }
                        String address1=JOptionPane.showInputDialog(null,"آدرس بیمار:");
                        if(address1== null) {
                            break;
                        }
                        String bloodType1=JOptionPane.showInputDialog(null,"گروه خونی بیمار:");
                        
                        if(bloodType1== null) {
                            break;
                        }
                        String currentCondition1=JOptionPane.showInputDialog(null,"وضعیت فعلی بیمار:");
                        if(currentCondition1== null) {
                            break;
                        }

                        String medicalInformation1=JOptionPane.showInputDialog(null,"اطلاعات پزشکی بیمار:");
                        if(medicalInformation1== null) {
                            break;
                        }

                        String emergencyPhoneNumber1=JOptionPane.showInputDialog(null,"شماره تماس اضطراری:");
                        if(emergencyPhoneNumber1== null) {
                            break;
                        }

                        Patient patient1= new Patient(name1,id1,age1,phoneNumber1,address1,bloodType1,currentCondition1,medicalInformation1,emergencyPhoneNumber1);
                        ArrayList<Doctor> doctors1= doctorDAO1.getAllDoctors();
                        String[] doctorOptions1= new String[doctors1.size()];
                        
                        for(int i=0; i<doctors1.size(); i++) {
                            doctorOptions1[i]=doctors1.get(i).getMedicalLicenseNumber()+" - "+doctors1.get(i).getName();
                        }
                        String selectedDoctor1=(String)JOptionPane.showInputDialog(null,"دکتر را انتخاب کنید:","پذیرش بخش بستری",JOptionPane.PLAIN_MESSAGE,null,doctorOptions1,doctorOptions1.length>0?doctorOptions1[0]:null);
                        
                        if(selectedDoctor1==null) {
                            break;
                        }
                        Doctor doctor1=null;

                        for(int i=0; i<doctors1.size(); i++) {
                            if(doctorOptions1[i].equals(selectedDoctor1)) {
                                doctor1=doctors1.get(i);
                                break;
                            }
                        }
                        boolean patientAdded= patientDAO1.addPatient(patient1);
                        
                        if(!patientAdded) {
                            JOptionPane.showMessageDialog(null,"ثبت بیمار در سیستم انجام نشد.");
                            break;
                        }
                        hospital.admit(patient1,doctor1);
                    break;
                    ///////////
                    case"3":
                        PatientDAO patientDAO2= new PatientDAO();
                        DoctorDAO doctorDAO2= new DoctorDAO();
                        String name2=JOptionPane.showInputDialog(null,"نام بیمار:");
                        if(name2==null) {
                            break;
                        }
                        String id2=JOptionPane.showInputDialog(null,"کد ملی بیمار:");
                        
                        if(id2== null) {
                            break;
                        }
                        String ageInput2=JOptionPane.showInputDialog(null,"سن بیمار:");
                        
                        if(ageInput2== null) {
                            break;
                        }
                        int age2;
                        try {
                            age2=Integer.parseInt(ageInput2);
                        } catch(NumberFormatException e) {
                            JOptionPane.showMessageDialog(null,"سن باید به صورت عدد وارد شود.");
                            break;
                        }
                        String phoneNumber2=JOptionPane.showInputDialog(null,"شماره تلفن بیمار:");
                        
                        if(phoneNumber2==null) {
                            break;
                        }

                        String address2=JOptionPane.showInputDialog(null,"آدرس بیمار:");
                        if(address2==null) {
                            break;
                        }
                        String bloodType2=JOptionPane.showInputDialog(null,"گروه خونی بیمار:");
                        if(bloodType2== null) {
                            break;
                        }
                        String currentCondition2=JOptionPane.showInputDialog(null,"وضعیت فعلی بیمار:");
                        if(currentCondition2== null) {
                            break;
                        }
                        String medicalInformation2=JOptionPane.showInputDialog(null,"اطلاعات پزشکی بیمار:");
                        if(medicalInformation2==null) {
                            break;
                        }
                        String emergencyPhoneNumber2=JOptionPane.showInputDialog(null,"شماره تماس اضطراری:");
                        
                        if(emergencyPhoneNumber2==null) {
                            break;
                        }

                        Patient patient2=new Patient(name2,id2,age2,phoneNumber2,address2,bloodType2,currentCondition2,medicalInformation2,emergencyPhoneNumber2);
                        ArrayList<Doctor> doctors2=doctorDAO2.getAllDoctors();
                        String[] doctorOptions2=new String[doctors2.size()];
                        
                        for(int i=0; i<doctors2.size(); i++) {
                            doctorOptions2[i]=doctors2.get(i).getMedicalLicenseNumber()+" - "+doctors2.get(i).getName();
                        }
                        String selectedDoctor2=(String)JOptionPane.showInputDialog(null,"دکتر را انتخاب کنید:","ثبت نوبت کلینیک",JOptionPane.PLAIN_MESSAGE,null,doctorOptions2,doctorOptions2.length>0?doctorOptions2[0]:null);
                        
                        if(selectedDoctor2== null) {
                            break;
                        }
                        Doctor doctor2=null;
                        
                        for(int i=0; i<doctors2.size(); i++) {
                            if(doctorOptions2[i].equals(selectedDoctor2)) {
                                doctor2=doctors2.get(i);
                                break;
                            }
                        }
                        String dateInput=JOptionPane.showInputDialog(null,"تاریخ نوبت را وارد کنید (yyyy-MM-dd):");
                        
                        if(dateInput== null) {
                            break;
                        }
                        LocalDate date;
                        try {
                            date=LocalDate.parse(dateInput);
                        }catch(Exception e) {
                            JOptionPane.showMessageDialog(null,"فرمت تاریخ نامعتبر است.");
                            break;
                        }
                        String timeInput=JOptionPane.showInputDialog(null,"زمان نوبت را وارد کنید (HH:mm):");
                        
                        if(timeInput== null) {
                            break;
                        }
                        LocalTime time;
                        try {
                            time=LocalTime.parse(timeInput);
                        }catch(Exception e) {
                            JOptionPane.showMessageDialog(null,"فرمت زمان نامعتبر است.");
                            break;
                        }
                        boolean patientAdde=patientDAO2.addPatient(patient2);

                        if(!patientAdde) {
                            JOptionPane.showMessageDialog(null,"ثبت بیمار در سیستم انجام نشد.");
                            break;
                        }
                        hospital.visit(patient2,doctor2,date, time);
                    break;
                    ///////////
                    case"4":
                    break;
                    
                    default:JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                    break;
                    }
                    break;      
                    
                    //////////////////////
                    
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
                	
                	default:JOptionPane.showMessageDialog(null, "گزینه نامعتبر است.");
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
