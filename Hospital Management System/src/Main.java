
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
                        hospital.emergency(patient, doctor);
                        if(hospital.getEmergency().hasPatient(patient)) {
                        	boolean a=patientDAO.addPatient(patient);
                        	if(!a) {
                        		JOptionPane.showInputDialog(null,"ثبت بیمار در سیستم انجام نشد.");
                        	}
                        }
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
                        hospital.admit(patient1,doctor1);
                        if(hospital.getEmergency().hasPatient(patient1)) {
                        	boolean a=patientDAO1.addPatient(patient1);
                        	if(!a) {
                        		JOptionPane.showInputDialog(null,"ثبت بیمار در سیستم انجام نشد.");
                        	}
                        }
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
                        hospital.visit(patient2,doctor2,date, time);
                        if(hospital.getEmergency().hasPatient(patient2)) {
                        	boolean a=patientDAO2.addPatient(patient2);
                        	if(!a) {
                        		JOptionPane.showInputDialog(null,"ثبت بیمار در سیستم انجام نشد.");
                        	}
                        }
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
                	
                	if(dischargeChoice==null) {
                		break;
                	}
                	switch (dischargeChoice) {
                	case"1":
                	    PatientDAO patientDAO3= new PatientDAO();
                	    String id3= JOptionPane.showInputDialog(null,"کد ملی بیمار:");
                	    if(id3==null) {
                	        break;
                	    }
                	    Patient patient3=patientDAO3.findPatientById(id3);
                	    if(patient3==null) {
                	        JOptionPane.showMessageDialog(null,"بیماری با این کد ملی پیدا نشد.");
                	        break;
                	    }
                	    hospital.disCharge(patient3, hospital.getEmergency());
                	    if(!hospital.getEmergency().hasPatient(patient3)) {
                	        JOptionPane.showMessageDialog(null,"بیمار با موفقیت از اورژانس ترخیص شد.");
                	    }
                	    break;
                	///
                	case"2":
                	    PatientDAO patientDAO4=new PatientDAO();
                	    String id4=JOptionPane.showInputDialog(null,"کد ملی بیمار:");
                	    if(id4== null) {
                	        break;
                	    }
                	    Patient patient4 = patientDAO4.findPatientById(id4);
                	    if(patient4 == null) {
                	        JOptionPane.showMessageDialog(null,"بیماری با این کد ملی پیدا نشد.");
                	        break;
                	    }
                	    hospital.disCharge(patient4, hospital.getInPatientWard());
                	    if(!hospital.getInPatientWard().hasPatient(patient4)) {
                	        JOptionPane.showMessageDialog(null,"بیمار با موفقیت از بخش بستری ترخیص شد.");
                	    }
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
                
                	case "1":
                	    PatientDAO patientDAO3=new PatientDAO();
                	    DoctorDAO doctorDAO3=new DoctorDAO();
                	    String id3=JOptionPane.showInputDialog(null,"کد ملی بیمار:");
                	    if(id3==null) {
                	        break;
                	    }
                	    Patient patient3= patientDAO3.findPatientById(id3);
                	    if(patient3== null) {
                	        String name3=JOptionPane.showInputDialog(null,"نام بیمار:");
                	        if(name3==null) {
                	            break;
                	        }
                	        String ageInput3=JOptionPane.showInputDialog(null,"سن بیمار:");
                	        if(ageInput3==null) {
                	            break;
                	        }
                	        int age3;
                	        try {
                	            age3=Integer.parseInt(ageInput3);
                	        } catch(NumberFormatException e) {
                	            JOptionPane.showMessageDialog(null,"سن باید به صورت عدد وارد شود.");
                	            break;
                	        }
                	        String phoneNumber3=JOptionPane.showInputDialog(null,"شماره تلفن بیمار:");

                	        if(phoneNumber3==null) {
                	            break;
                	        }
                	        String address3=JOptionPane.showInputDialog(null,"آدرس بیمار:");
                	        if(address3== null) {
                	            break;
                	        }
                	        String bloodType3=JOptionPane.showInputDialog(null,"گروه خونی بیمار:");
                	        if(bloodType3== null) {
                	            break;
                	        }
                	        String currentCondition3=JOptionPane.showInputDialog(null,"وضعیت فعلی بیمار:");
                	        if(currentCondition3==null) {
                	            break;
                	        }
                	        String medicalInformation3=JOptionPane.showInputDialog(null,"اطلاعات پزشکی بیمار:");
                	        if(medicalInformation3==null) {
                	            break;
                	        }
                	        String emergencyPhoneNumber3=JOptionPane.showInputDialog(null,"شماره تماس اضطراری:");
                	        if(emergencyPhoneNumber3==null) {
                	            break;
                	        }
                	        patient3=new Patient(name3,id3,age3,phoneNumber3,address3,bloodType3,currentCondition3,medicalInformation3,emergencyPhoneNumber3);
                	    }
                	    ArrayList<Doctor> doctors3=doctorDAO3.getAllDoctors();
                	    String[] doctorOptions3=new String[doctors3.size()];
                	    for(int i=0; i<doctors3.size(); i++) {
                	        doctorOptions3[i] =
                	            doctors3.get(i).getMedicalLicenseNumber()+" - "+doctors3.get(i).getName();
                	    }
                	    String selectedDoctor3=(String) JOptionPane.showInputDialog(null,"دکتر را انتخاب کنید:","ثبت نوبت کلینیک",JOptionPane.PLAIN_MESSAGE,null,doctorOptions3,doctorOptions3.length > 0 ? doctorOptions3[0] : null);
                	    if(selectedDoctor3==null) {
                	        break;
                	    }
                	    Doctor doctor3=null;
                	    for(int i=0; i<doctors3.size(); i++) {
                	        if(doctorOptions3[i].equals(selectedDoctor3)) {
                	            doctor3= doctors3.get(i);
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
                	    hospital.visit(patient3, doctor3, date, time);
                	    if(hospital.getSpacialtyClinic().hasPatient(patient3)) {
                	        if(patientDAO3.findPatientById(id3) == null) {
                	            boolean patientAdded = patientDAO3.addPatient(patient3);
                	            if(!patientAdded) {
                	            	JOptionPane.showMessageDialog(null,"ثبت بیمار در سیستم انجام نشد.");
                	            }
                	        }
                	    }
                	break;
                	    ////
                	
                	case"2":
                	    String appointmentId=JOptionPane.showInputDialog(null,"شناسه نوبت را وارد کنید:","جستجوی نوبت",JOptionPane.PLAIN_MESSAGE);
                	    if(appointmentId==null) {
                	        break;
                	    }
                	    Appointment appointment= hospital.findAppointmentById(appointmentId);
                	    if(appointment==null) {
                	        JOptionPane.showMessageDialog(null, "نوبت موردنظر پیدا نشد.");
                	        break;
                	    }
                	    appointment.showAppointmentInformation();
                	 break;
                	////    
                	
                	case"3":
                		JOptionPane.showMessageDialog(null," لیست انتظار");
                		hospital.showWaitingAppointments();
                	break;
                	//////
                	case "4":
                		JOptionPane.showMessageDialog(null,"نوبت‌های امروز");
                		hospital.showTodayAppointments();
                	break;
                	///
                	case"5":
                		JOptionPane.showMessageDialog(null,"نوبت های امروز دکتر");
                		DoctorDAO doctorDAO4=new DoctorDAO();
                		ArrayList<Doctor> doctors4=doctorDAO4.getAllDoctors();
                		String[] doctorOptions4= new String[doctors4.size()];
                		
                		for(int i=0; i<doctors4.size(); i++) {
                			doctorOptions4[i]=doctors4.get(i).getMedicalLicenseNumber()+ " - "+doctors4.get(i).getName();
                		}
                		String selectedDoctor4=(String)JOptionPane.showInputDialog(null,"دکتر را انتخاب کنید:","نوبت‌های امروز دکتر",JOptionPane.PLAIN_MESSAGE,null,doctorOptions4,doctorOptions4.length>0?doctorOptions4[0]:null);
                		if(selectedDoctor4==null) {
                			break;
                		}
                		Doctor doctor4=null;
                		for(int i=0; i<doctors4.size(); i++) {
                			if(doctorOptions4[i].equals(selectedDoctor4)) {
                				doctor4=doctors4.get(i);
                				break;
                			}
                		}
                		hospital.showTodayDoctorAppointment(doctor4);
                	break;
                	///
                	case"6":
                		String appointmentId2=JOptionPane.showInputDialog(null,"تکمیل نوبت","شناسه نوبت را وارد کنید.");
                		if(appointmentId2==null) {
                			break;
                		}
                		hospital.completeVisit(appointmentId2);
                	break;
                	///
                	case"7":JOptionPane.showMessageDialog(null,"بازگشت");
                	break;
                	
                	default:JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                	break;
                    }
                break;
                
                //////////
                
                case"4":String managementChoic= JOptionPane.showInputDialog(null,"مدیریت بخش‌ها و اطلاعات\n\n"+"1. مدیریت شیفت‌ها\n"+"2. اطلاعات بخش‌ها\n"+"3. اطلاعات پزشکان\n"+"4. اطلاعات بیماران\n"+"5. بازگشت\n\n"+"شماره گزینه را وارد کنید:","مدیریت بخش‌ها و اطلاعات",JOptionPane.PLAIN_MESSAGE);
                	if(managementChoic== null) {
                		break;
                	}
                	switch(managementChoic) {
                	
                	case"1":
                		String shiftChoice=JOptionPane.showInputDialog(null,"مدیریت شیفت‌ها\n\n"+"1. ثبت شیفت\n"+"2. نمایش شیفت\n"+"3.بررسی حضور دکتر\n\n"+" 4.بازگشت\n\n"+"شماره گزینه را وارد کنید:","مدیریت شیفت‌ها",JOptionPane.PLAIN_MESSAGE);
                		if(shiftChoice==null) {
                			break;
                		}
                		switch(shiftChoice) {
                		case"1":
                			DoctorDAO doctorDAO5=new DoctorDAO();
                			ArrayList<Doctor> doctors5=doctorDAO5.getAllDoctors();
                			String[] doctorOptions5=new String[doctors5.size()];
                			
                			for(int i=0; i<doctors5.size(); i++) {
                				doctorOptions5[i]=doctors5.get(i).getMedicalLicenseNumber()+" - "+doctors5.get(i).getName();
                			}
                			String selectedDoctor5=(String)JOptionPane.showInputDialog(null,"دکتر را انتخاب کنید:","ثبت شیفت",JOptionPane.PLAIN_MESSAGE,null,doctorOptions5,doctorOptions5.length>0?doctorOptions5[0]:null);
                			if(selectedDoctor5==null) {
                				break;
                			}
                			Doctor doctor5=null;
                			
                			for(int i=0; i<doctors5.size(); i++) {
                				if(doctorOptions5[i].equals(selectedDoctor5)) {
                					doctor5=doctors5.get(i);
                					break;
                				}
                			}
                			String dateInput5=JOptionPane.showInputDialog(null,"تاریخ شیفت را وارد کنید (yyyy-MM-dd):");
                			if(dateInput5==null) {
                				break;
                			}
                			LocalDate date5;
                			try {
                				date5=LocalDate.parse(dateInput5);
                			}catch(Exception e) {
                				JOptionPane.showMessageDialog(null,"فرمت تاریخ نامعتبر است.");
                				break;
                			}
                			String[] shiftOptions={"صبح","عصر","شب"};
                			String selectedShiftName=(String)JOptionPane.showInputDialog(null,"شیفت را انتخاب کنید:","ثبت شیفت",JOptionPane.PLAIN_MESSAGE,null,shiftOptions,shiftOptions[0]);
                			if(selectedShiftName==null) {
                				break;
                			}
                			Shift selectedShift=null;
                			if(selectedShiftName.equals("صبح")) {
                				selectedShift=hospital.getMorning();
                			}
                			if(selectedShiftName.equals("عصر")) {
                				selectedShift=hospital.getEvening();
                			}
                			if(selectedShiftName.equals("شب")) {
                				selectedShift=hospital.getNight();
                			}
                			hospital.setDocShift(doctor5,date5,selectedShift);
                		break;
                		///
                		case"2":
                			String dateInput6=JOptionPane.showInputDialog(null,"تاریخ را وارد کنید (yyyy-MM-dd):","نمایش شیفت",JOptionPane.PLAIN_MESSAGE);
                			if(dateInput6==null) {
                				break;
                			}
                			LocalDate date6;
                			try {
                				date6=LocalDate.parse(dateInput6);
                			}catch(Exception e) {
                				JOptionPane.showMessageDialog(null,"فرمت تاریخ نامعتبر است.");
                				break;
                			}
                			hospital.showShiftsByDate(date6);
                		break;
                		///
                		
                		case"3":
                			DoctorDAO doctorDAO6=new DoctorDAO();
                			ArrayList<Doctor> doctors6= doctorDAO6.getAllDoctors();
                			String[] doctorOptions6= new String[doctors6.size()];
                			
                			for(int i=0; i<doctors6.size(); i++) {
                				doctorOptions6[i]=doctors6.get(i).getMedicalLicenseNumber()+" - "+doctors6.get(i).getName();
                			}
                			String selectedDoctor6=(String)JOptionPane.showInputDialog(null,"دکتر را انتخاب کنید:","بررسی حضور دکتر",JOptionPane.PLAIN_MESSAGE,null,doctorOptions6,doctorOptions6.length>0?doctorOptions6[0]:null);
                			if(selectedDoctor6==null) {
                				break;
                			}
                			Doctor doctor6=null;
                			for(int i=0; i<doctors6.size(); i++) {
                				if(doctorOptions6[i].equals(selectedDoctor6)) {
                					doctor6=doctors6.get(i);
                					break;
                				}
                			}
                			
                			String dateInput3=JOptionPane.showInputDialog(null,"تاریخ را وارد کنید (yyyy-MM-dd):");
                			
                			if(dateInput3==null) {
                				break;
                			}
                			
                			LocalDate date7;
                			try {
                				date7=LocalDate.parse(dateInput3);
                			}catch(Exception e) {
                				JOptionPane.showMessageDialog(null,"فرمت تاریخ نامعتبر است.");
                				break;
                			}
                			
                			String timeInput6=JOptionPane.showInputDialog(null,"ساعت را وارد کنید (HH:mm):");
                			
                			if(timeInput6==null) {
                				break;
                			}
                			
                			LocalTime time6;
                			
                			try {
                				time6=LocalTime.parse(timeInput6);
                			}catch(Exception e) {
                				JOptionPane.showMessageDialog(null,"فرمت زمان نامعتبر است.");
                				break;
                			}
                			
                			if(hospital.checkDocShift(doctor6,date7,time6)) {
                				JOptionPane.showMessageDialog(null,"دکتر در این تاریخ و ساعت حضور دارد.");
                			}else {
                				JOptionPane.showMessageDialog(null,"دکتر در این تاریخ و ساعت حضور ندارد.");
                			}
                		break;
                		
                		case"4":
                			break;
                		
                		default:
                			JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                		break;
                		}
                	break;
                	///////////
                	case"2":
                		String departmentInformationChoice=JOptionPane.showInputDialog(null,"اطلاعات بخش‌ها\n\n"+"1. نمایش نام بخش‌ها\n"+"2. نمایش اطلاعات بخش‌ها\n"+"3. نمایش بیماران بخش‌ها\n"+"4. نمایش پزشکان بخش‌ها\n"+"5. بازگشت\n\n"+"شماره گزینه را وارد کنید:","اطلاعات بخش‌ها",JOptionPane.PLAIN_MESSAGE);
                		if(departmentInformationChoice==null) {
                			break;
                		}
                		switch(departmentInformationChoice) {
                		case"1":
                			hospital.showDepartmentsName();
                		break;
                		///
                		case"2":
                			hospital.showDepartmentsInformation();
                		break;
                		///
                		case"3":
                			hospital.showAllPatients();
                		break;
                		///
                		case"4":
                			hospital.showAllDoctors();
                		break;
                		
                		case"5":
                			break;
                		
                		default:
                			JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                		break;
                		}
                	break;
                	////////
                	case"3":
                		String doctorInformationChoice=JOptionPane.showInputDialog(null,"اطلاعات پزشکان\n\n"+"1. نمایش اطلاعات کامل پزشک\n"+"2. نمایش اطلاعات کاری پزشک\n"+"3. بازگشت\n\n"+"شماره گزینه را وارد کنید:","اطلاعات پزشکان",JOptionPane.PLAIN_MESSAGE);
                		if(doctorInformationChoice==null) {
                			break;
                		}
                		switch(doctorInformationChoice) {
                		case"1":
                			DoctorDAO doctorDAO7=new DoctorDAO();
                			ArrayList<Doctor> doctors7=doctorDAO7.getAllDoctors();
                			String[] doctorOptions7=new String[doctors7.size()];
                			for(int i=0; i<doctors7.size(); i++) {
                				doctorOptions7[i]=doctors7.get(i).getMedicalLicenseNumber()+" - "+doctors7.get(i).getName();
                			}
                			String selectedDoctor7=(String)JOptionPane.showInputDialog(null,"دکتر را انتخاب کنید:","اطلاعات کامل پزشک",JOptionPane.PLAIN_MESSAGE,null,doctorOptions7,doctorOptions7.length>0?doctorOptions7[0]:null);
                			if(selectedDoctor7==null) {
                				break;
                			}
                			for(int i=0; i<doctors7.size(); i++) {
                				if(doctorOptions7[i].equals(selectedDoctor7)) {
                					doctors7.get(i).showInformation();
                					break;
                				}
                			}
                		break;
                		///
                		case"2":
                			DoctorDAO doctorDAO8=new DoctorDAO();
                			ArrayList<Doctor> doctors8=doctorDAO8.getAllDoctors();
                			String[] doctorOptions8=new String[doctors8.size()];
                			
                			for(int i=0; i<doctors8.size(); i++) {
                				doctorOptions8[i]=doctors8.get(i).getMedicalLicenseNumber()+" - "+doctors8.get(i).getName();
                			}
                			
                			String selectedDoctor8=(String)JOptionPane.showInputDialog(null,"دکتر را انتخاب کنید:","اطلاعات کاری پزشک",JOptionPane.PLAIN_MESSAGE,null,doctorOptions8,doctorOptions8.length>0?doctorOptions8[0]:null);
                			if(selectedDoctor8==null) {
                				break;
                			}
                			for(int i=0; i<doctors8.size(); i++) {
                				if(doctorOptions8[i].equals(selectedDoctor8)) {
                					doctors8.get(i).showDoctorInformation();
                					break;
                				}
                			}
                		break;
                		
                		case"3":
                			break;
                		
                		default:
                			JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                		break;
                		}
                	break;
                	////
                	case"4":
                		String patientInformationChoice=JOptionPane.showInputDialog(null,"اطلاعات بیماران\n\n"+"1. نمایش اطلاعات کامل بیمار\n"+"2. نمایش اطلاعات پزشکی بیمار\n"+"3. نمایش اطلاعات تماس بیمار\n"+"4. بازگشت\n\n"+"شماره گزینه را وارد کنید:","اطلاعات بیماران",JOptionPane.PLAIN_MESSAGE);
                		if(patientInformationChoice==null) {
                			break;
                		}
                		switch(patientInformationChoice) {
                		case"1":
                			PatientDAO patientDAO7= new PatientDAO();
                			ArrayList<Patient> patients7= patientDAO7.getAllPatients();
                			String[] patientOptions7= new String[patients7.size()];
                			for(int i=0; i<patients7.size(); i++) {
                				patientOptions7[i]=patients7.get(i).getPatientId()+" - "+patients7.get(i).getName();
                			}
                			String selectedPatient7=(String)JOptionPane.showInputDialog(null,"بیمار را انتخاب کنید:","اطلاعات کامل بیمار",JOptionPane.PLAIN_MESSAGE,null,patientOptions7,patientOptions7.length>0?patientOptions7[0]:null);
                			if(selectedPatient7==null) {
                				break;
                			}
                			for(int i=0; i<patients7.size(); i++) {
                				if(patientOptions7[i].equals(selectedPatient7)) {
                					patients7.get(i).showInformation();
                					break;
                				}
                			}
                		break;
                		///
                		case"2":
                			PatientDAO patientDAO8= new PatientDAO();
                			ArrayList<Patient> patients8= patientDAO8.getAllPatients();
                			String[] patientOptions8= new String[patients8.size()];
                			for(int i=0; i<patients8.size(); i++) {
                				patientOptions8[i]= patients8.get(i).getPatientId()+" - "+patients8.get(i).getName();
                			}
                			String selectedPatient8= (String)JOptionPane.showInputDialog(null,"بیمار را انتخاب کنید:","اطلاعات پزشکی بیمار",JOptionPane.PLAIN_MESSAGE,null,patientOptions8,patientOptions8.length>0?patientOptions8[0]:null);
                			if(selectedPatient8==null) {
                				break;
                			}
                			for(int i=0; i<patients8.size(); i++) {
                				if(patientOptions8[i].equals(selectedPatient8)) {
                					patients8.get(i).showMedicalInformation();
                					break;
                				}
                			}
                		break;
                		///////
                		case"3":
                			PatientDAO patientDAO9=new PatientDAO();
                			ArrayList<Patient> patients9=patientDAO9.getAllPatients();
                			String[] patientOptions9=new String[patients9.size()];
                			for(int i=0; i<patients9.size(); i++) {
                				patientOptions9[i]=patients9.get(i).getPatientId()+" - "+patients9.get(i).getName();
                			}
                			String selectedPatient9=(String)JOptionPane.showInputDialog(null,"بیمار را انتخاب کنید:","اطلاعات تماس بیمار",JOptionPane.PLAIN_MESSAGE,null,patientOptions9,patientOptions9.length>0?patientOptions9[0]:null);
                			if(selectedPatient9==null) {
                				break;
                			}
                			for(int i=0; i<patients9.size(); i++) {
                				if(patientOptions9[i].equals(selectedPatient9)) {
                					patients9.get(i).showContactInformation();
                					break;
                				}
                			}
                		break;
                		///
                		case"4":
                			break;
                		
                		default:
                			JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                		break;
                		}
                	break;
                	
                	case"5":
                	break;
                	
                	default:JOptionPane.showMessageDialog(null, "گزینه نامعتبر است.");
                	break;
                	}
                break;
                
                ////////
                
                case"5":String financialChoice= JOptionPane.showInputDialog(null,"امور مالی\n\n"+"1. ثبت پرداخت صورتحساب\n"+"2. نمایش صورتحساب\n"+"3. گزارش درآمد\n"+"4. گزارش بودجه\n"+"5. بازگشت\n\n"+"شماره گزینه را وارد کنید:","امور مالی",JOptionPane.PLAIN_MESSAGE);
                
                    if(financialChoice== null) {
                        break;
                    }
                    
                    switch (financialChoice) {
                    	case"1":
                    		ArrayList<Bill> unpaidBills=new ArrayList<>();
                    		for(int i=0; i<hospital.getBillingSystem().getBills().size(); i++) {
                    			Bill bill=hospital.getBillingSystem().getBills().get(i);
                    			if(bill.getPaymentDay()==null) {
                    				unpaidBills.add(bill);
                    			}
                    		}
                    		if(unpaidBills.size()==0) {
                    			JOptionPane.showMessageDialog(null,"صورتحساب پرداخت‌نشده‌ای وجود ندارد.");
                    			break;
                    		}
                    		String[] billOptions=new String[unpaidBills.size()];
                    		for(int i=0; i<unpaidBills.size(); i++) {
                    			billOptions[i]=unpaidBills.get(i).getPatient().getPatientId()+" - "+unpaidBills.get(i).getPatient().getName()+" - "+unpaidBills.get(i).getAmount();
                    		}
                    		String selectedBill=(String)JOptionPane.showInputDialog(null,"صورتحساب را انتخاب کنید:","ثبت پرداخت صورتحساب",JOptionPane.PLAIN_MESSAGE,null,billOptions,billOptions[0]);
                    		if(selectedBill==null) {
                    			break;
                    		}
                    		for(int i=0; i<unpaidBills.size(); i++) {
                    			if(billOptions[i].equals(selectedBill)) {
                    				hospital.getBillingSystem().payBill(unpaidBills.get(i));
                    				break;
                    			}
                    		}
                    	break;
                    	
                    	case"2":
                    		String billInformationChoice=JOptionPane.showInputDialog(null,"نمایش صورتحساب\n\n"+"1. نمایش صورتحساب بیمار\n"+"2. نمایش صورتحساب با جزئیات\n"+"3. نمایش صورتحساب‌های پرداخت‌نشده\n"+"4. نمایش صورتحساب‌های پرداخت‌شده امروز\n"+"5. بازگشت\n\n"+"شماره گزینه را وارد کنید:","نمایش صورتحساب",JOptionPane.PLAIN_MESSAGE);
                    		
                    		if(billInformationChoice==null) {
                    			break;
                    		}
                    		
                    		switch(billInformationChoice) {
                    		case"1":
                    			PatientDAO patientDAO10=new PatientDAO();
                    			ArrayList<Patient> patients10=patientDAO10.getAllPatients();
                    			String[] patientOptions10=new String[patients10.size()];
                    			
                    			for(int i=0; i<patients10.size(); i++) {
                    				patientOptions10[i]=patients10.get(i).getPatientId()+" - "+patients10.get(i).getName();
                    			}
                    			String selectedPatient10=(String)JOptionPane.showInputDialog(null,"بیمار را انتخاب کنید:","نمایش صورتحساب بیمار",JOptionPane.PLAIN_MESSAGE,null,patientOptions10,patientOptions10.length>0?patientOptions10[0]:null);
                    			if(selectedPatient10==null) {
                    				break;
                    			}
                    			for(int i=0; i<patients10.size(); i++) {
                    				if(patientOptions10[i].equals(selectedPatient10)) {
                    					hospital.getBillingSystem().showPatientBill(patients10.get(i));
                    					break;
                    				}
                    			}
                    		break;
                    		/////
                    		case"2":
                    			ArrayList<Bill> bills10=hospital.getBillingSystem().getBills();
                    			if(bills10.size()==0) {
                    				JOptionPane.showMessageDialog(null,"صورتحساب موجود نیست.");
                    				break;
                    			}
                    			String[] billOptions10=new String[bills10.size()];
                    			for(int i=0; i<bills10.size(); i++) {
                    				billOptions10[i]=bills10.get(i).getBillId()+" - "+bills10.get(i).getPatient().getName();
                    			}
                    			String selectedBill10=(String)JOptionPane.showInputDialog(null,"صورتحساب را انتخاب کنید:","صورتحساب با جزئیات",JOptionPane.PLAIN_MESSAGE,null,billOptions10,billOptions10[0]);
                    			if(selectedBill10==null) {
                    				break;
                    			}
                    			for(int i=0; i<bills10.size(); i++) {
                    				if(billOptions10[i].equals(selectedBill10)) {
                    					bills10.get(i).showDetaileBill();
                    					break;
                    				}
                    			}
                    		break;
                    		//////
                    		case"3":
                    			hospital.getBillingSystem().showUnpaidBills();
                    		break;
                    		///////
                    		case"4":
                    			hospital.getBillingSystem().showTodayPaidBills();
                    		break;
                    		
                    		case"5":
                    		break;
                    		
                    		default:
                    			JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                    		break;
                    		}
                    	break;
                    	///////
                        case"3":
                        	String incomeChoice=JOptionPane.showInputDialog(null,"گزارش درآمد\n\n"+"1. درآمد کل بیمارستان\n"+"2. درآمد بخش‌ها\n"+"3. درآمد روزانه\n"+"4. بازگشت\n\n"+"شماره گزینه را وارد کنید:","گزارش درآمد",JOptionPane.PLAIN_MESSAGE);
                        	if(incomeChoice==null) {
                        		break;
                        	}
                        	switch(incomeChoice) {
                        	case"1":
                        		hospital.getBillingSystem().showTotalIncome();
                        	break;
                        	//////
                        	case"2":
                        		hospital.getBillingSystem().showDepartmentsIncome();
                        	break;
                        	/////
                        	case"3":
                        		String dateInput10=JOptionPane.showInputDialog(null,"تاریخ را وارد کنید (yyyy-MM-dd):","درآمد روزانه",JOptionPane.PLAIN_MESSAGE);
                        		if(dateInput10==null) {
                        			break;
                        		}
                        		LocalDate date10;
                        		try {
                        			date10=LocalDate.parse(dateInput10);
                        		}catch(Exception e) {
                        			JOptionPane.showMessageDialog(null,"فرمت تاریخ نامعتبر است.");
                        			break;
                        		}
                        		hospital.getBillingSystem().showDailyIncome(date10);
                        	break;
                        	
                        	case"4":
                        		break;
                        	
                        	default:
                        		JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                        	break;
                        	}
                        break; 
                        
                        case"4":
                        	String budgetChoice=JOptionPane.showInputDialog(null,"گزارش بودجه\n\n"+"1. گزارش بودجه بیمارستان\n"+"2. گزارش بودجه بخش‌ها\n"+"3. بازگشت\n\n"+"شماره گزینه را وارد کنید:","گزارش بودجه",JOptionPane.PLAIN_MESSAGE);
                        	if(budgetChoice==null) {
                        		break;
                        	}
                        	switch(budgetChoice) {
                        	case"1":
                        		hospital.getBillingSystem().showBudget();
                        	break;
                        	////
                        	case"2":
                        		hospital.showDepartmentsBudget();
                        	break;
                        	
                        	case"3":
                        		break;
                        	
                        	default:
                        		JOptionPane.showMessageDialog(null,"گزینه نامعتبر است.");
                        	break;
                        	}
                        break;
                        
                        case"5":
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
