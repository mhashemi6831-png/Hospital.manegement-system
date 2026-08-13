import java.sql.*;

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
}