import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class AppointmentDAO {
	
    public boolean addAppointment(Appointment appointment) {
    	
        try (Connection connection = DatabaseConnection.getConnection()) {
            String getLastIdSql ="SELECT appointmentId FROM Appointment "+"ORDER BY CAST(SUBSTRING(appointmentId, 2) AS UNSIGNED) DESC "+"LIMIT 1";
            int nextId = 1;
            
            try (PreparedStatement statement =connection.prepareStatement(getLastIdSql);ResultSet resultSet = statement.executeQuery()) {
            	
                if (resultSet.next()) {
                    String lastId = resultSet.getString("appointmentId");
                    int lastNumber = Integer.parseInt(lastId.substring(1));
                    nextId = lastNumber + 1;
                }
            }
            Appointment.setNextId(nextId);
            appointment.setAppointmentId("A" + String.format("%03d", nextId));
            String sql ="INSERT INTO Appointment "+"(appointmentId, patientId, doctorId, departmentName, " +"appointmentStatus, appointmentDate, appointmentTime) "+"VALUES (?, ?, ?, ?, ?, ?, ?)";
            
            try (PreparedStatement statement =connection.prepareStatement(sql)) {
                statement.setString(1, appointment.getAppointmentId());
                statement.setString(2, appointment.getPatient().getPatientId());
                statement.setString(3, appointment.getDoctor().getId());
                statement.setString(4, appointment.getDepartment().getDepartmentName());
                statement.setString(5, appointment.getAppointmentStatus());
                statement.setDate(6, Date.valueOf(appointment.getAppointmentDate()));
                statement.setTime(7, Time.valueOf(appointment.getAppointmentTime()));
                statement.executeUpdate();
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public Appointment findAppointmentById(String appointmentId) {
        String sql = "SELECT * FROM Appointment WHERE appointmentId=?";
        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, appointmentId);
            
            try (ResultSet result = statement.executeQuery()) {
            	
                if (result.next()) {
                    Patient patient = new PatientDAO().findPatientById(result.getString("patientId"));
                    Doctor doctor = new DoctorDAO().findDoctorById(result.getString("doctorId"));
                    Department department = new DepartmentDAO().findDepartmentByName(result.getString("departmentName"));

                    if (patient == null || doctor == null || department == null) {
                        return null;
                    }
                    Appointment appointment = new Appointment(patient,doctor,department,result.getDate("appointmentDate").toLocalDate(),result.getTime("appointmentTime").toLocalTime());
                    appointment.setAppointmentId(result.getString("appointmentId"));appointment.setAppointmentStatus(result.getString("appointmentStatus"));
                    return appointment;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public ArrayList<Appointment> getAllAppointments() {
        ArrayList<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM Appointment";

        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql);ResultSet result = statement.executeQuery()) {

            while (result.next()) {Patient patient = new PatientDAO().findPatientById(result.getString("patientId"));
                Doctor doctor = new DoctorDAO().findDoctorById(result.getString("doctorId"));
                Department department = new DepartmentDAO().findDepartmentByName(result.getString("departmentName"));

                if (patient != null && doctor != null && department != null) {
                    Appointment appointment = new Appointment(patient,doctor,department,result.getDate("appointmentDate").toLocalDate(),result.getTime("appointmentTime").toLocalTime());
                    appointment.setAppointmentId(result.getString("appointmentId"));
                    appointment.setAppointmentStatus(result.getString("appointmentStatus"));
                    appointments.add(appointment);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return appointments;
    }
    public ArrayList<Appointment> getAppointmentsByDoctor(Doctor doctor, LocalDate date) {
        ArrayList<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM Appointment WHERE doctorId=? AND appointmentDate=?";

        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, doctor.getId());
            statement.setDate(2, Date.valueOf(date));

            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    Patient patient = new PatientDAO().findPatientById(result.getString("patientId"));
                    Department department = new DepartmentDAO().findDepartmentByName(result.getString("departmentName"));

                    if (patient != null && department != null) {Appointment appointment = new Appointment(patient,doctor,department,result.getDate("appointmentDate").toLocalDate(),result.getTime("appointmentTime").toLocalTime());
                        appointment.setAppointmentId(result.getString("appointmentId"));
                        appointment.setAppointmentStatus(result.getString("appointmentStatus"));
                        appointments.add(appointment);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return appointments;
    }
    public ArrayList<Appointment> getAppointmentsByDate(LocalDate date) {
        ArrayList<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM Appointment WHERE appointmentDate=?";

        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(date));

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    Patient patient = new PatientDAO().findPatientById(result.getString("patientId"));
                    Doctor doctor = new DoctorDAO().findDoctorById(result.getString("doctorId"));
                    Department department = new DepartmentDAO().findDepartmentByName(result.getString("departmentName"));

                    if (patient != null && doctor != null && department != null) {Appointment appointment = new Appointment(patient,doctor,department,result.getDate("appointmentDate").toLocalDate(),result.getTime("appointmentTime").toLocalTime());
                        appointment.setAppointmentId(result.getString("appointmentId"));
                        appointment.setAppointmentStatus(result.getString("appointmentStatus"));
                        appointments.add(appointment);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return appointments;
    }
    public boolean updateAppointmentStatus(Appointment appointment) {
        String sql="UPDATE Appointment SET appointmentStatus=? WHERE appointmentId=?";
        
        try(Connection connection=DatabaseConnection.getConnection();
            PreparedStatement statement= connection.prepareStatement(sql)) {
            statement.setString(1,appointment.getAppointmentStatus());
            statement.setString(2,appointment.getAppointmentId());
            int rowsAffected=statement.executeUpdate();
            return rowsAffected>0;
        }catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public ArrayList<Appointment> getAppointmentsByDepartment(Department department,LocalDate date) {
        ArrayList<Appointment> appointments=new ArrayList<>();
        String sql="SELECT * FROM Appointment WHERE departmentName=? AND appointmentDate=?";
        try(Connection connection=DatabaseConnection.getConnection();
            PreparedStatement statement=connection.prepareStatement(sql)) {
            statement.setString(1,department.getDepartmentName());
            statement.setDate(2,Date.valueOf(date));
            
            try(ResultSet result=statement.executeQuery()) {
            	
                while(result.next()) {
                	
                    Patient patient=new PatientDAO().findPatientById(result.getString("patientId"));
                    Doctor doctor=new DoctorDAO().findDoctorById(result.getString("doctorId"));
                    
                    if(patient!=null && doctor!=null) {Appointment appointment=new Appointment(patient,doctor,department,result.getDate("appointmentDate").toLocalDate(),result.getTime("appointmentTime").toLocalTime());
                        appointment.setAppointmentId(result.getString("appointmentId"));
                        appointment.setAppointmentStatus(result.getString("appointmentStatus"));
                        appointments.add(appointment);
                    }
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return appointments;
    }
    public ArrayList<Appointment> getAppointmentsByDoctorAndDepartment(Doctor doctor,Department department) {
        ArrayList<Appointment> appointments=new ArrayList<>();
        String sql="SELECT * FROM Appointment WHERE doctorId=? AND departmentName=?";
        
        try(Connection connection=DatabaseConnection.getConnection();PreparedStatement statement=connection.prepareStatement(sql)) {
            statement.setString(1,doctor.getId());
            statement.setString(2,department.getDepartmentName());
            
            try(ResultSet result=statement.executeQuery()) {
            	
                while(result.next()) {
                    Patient patient=new PatientDAO().findPatientById(result.getString("patientId"));
                    
                    if(patient!=null) {
                        Appointment appointment=new Appointment( patient,doctor, department,result.getDate("appointmentDate").toLocalDate(),result.getTime("appointmentTime").toLocalTime());
                        appointment.setAppointmentId(result.getString("appointmentId"));
                        appointment.setAppointmentStatus(result.getString("appointmentStatus"));
                        appointments.add(appointment);
                    }
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return appointments;
    }
    
    
    
}