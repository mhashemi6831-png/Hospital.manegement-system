import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class ShiftDAO {
	
    public boolean addShift(Shift shift) {
        String sql = "INSERT INTO Shift " +"(shiftId, shiftName, doctor, date, startTime, endTime) "+"VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection connection= DatabaseConnection.getConnection();PreparedStatement statement= connection.prepareStatement(sql)) {
            statement.setString(1, shift.getShiftId());
            statement.setString(2, shift.getShiftName());
            statement.setString(3, shift.getDoctor().getId());
            statement.setObject(4, shift.getDate());
            statement.setObject(5, shift.getStartTime());
            statement.setObject(6, shift.getEndTime());
            statement.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public Shift findShiftById(String shiftId) {
        String sql = "SELECT * FROM Shift WHERE shiftId=?";

        try (Connection connection=DatabaseConnection.getConnection();PreparedStatement statement= connection.prepareStatement(sql)) {
        	statement.setString(1, shiftId);

        	try (ResultSet result= statement.executeQuery()) {

        		if (result.next()) {
        			Doctor doctor= new DoctorDAO().findDoctorById(result.getString("doctor"));

        			if (doctor==null) {
                        return null;
                    }
        			LocalDate date= result.getObject("date", LocalDate.class);
                    LocalTime startTime=result.getObject("startTime", LocalTime.class);
                    LocalTime endTime= result.getObject("endTime", LocalTime.class);
                    Shift shift= new Shift(result.getString("shiftName"),doctor,date,startTime,endTime);
                    shift.setShiftId(result.getString("shiftId"));
                    return shift;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public ArrayList<Shift> getShiftsByDate(LocalDate date) {
    	ArrayList<Shift> shifts = new ArrayList<>();
    	String sql = "SELECT * FROM Shift WHERE date=?";
    	
    	try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
    		statement.setObject(1, date);
            
            try (ResultSet result = statement.executeQuery()) {
            	
            	while (result.next()) {
            		Doctor doctor= new DoctorDAO().findDoctorById(result.getString("doctor"));
            		
            		if (doctor != null) {
            			LocalDate shiftDate=result.getObject("date", LocalDate.class);
            			LocalTime startTime=result.getObject("startTime", LocalTime.class);
            			LocalTime endTime=result.getObject("endTime", LocalTime.class);
            			Shift shift = new Shift(result.getString("shiftName"),doctor, shiftDate, startTime, endTime);
            			shift.setShiftId(result.getString("shiftId"));
            			shifts.add(shift);
            		}
            	}
            }
    	} catch (SQLException e) {
    		e.printStackTrace();
    	}
    	return shifts;
    }
    public boolean removeShift(String shiftId) {
    	String sql = "DELETE FROM Shift WHERE shiftId=?";
    	
    	try (Connection connection= DatabaseConnection.getConnection(); PreparedStatement statement= connection.prepareStatement(sql)) {
    		statement.setString(1,shiftId);
    		int rows = statement.executeUpdate();
            return rows > 0;
    	} catch (SQLException e) {
        	e.printStackTrace();
        	return false;
        }
    }
    public ArrayList<Shift> getAllShifts() {
    	ArrayList<Shift> shifts=new ArrayList<>();
    	String sql = "SELECT *FROM Shift";
    	
    	try (Connection connection= DatabaseConnection.getConnection(); PreparedStatement statement= connection.prepareStatement(sql);
    		ResultSet result = statement.executeQuery()) {
    		
    		while (result.next()) {
    			
                Doctor doctor= new DoctorDAO().findDoctorById(result.getString("doctor"));

                if (doctor!= null) {
                	LocalDate date= result.getObject("date", LocalDate.class);
                    LocalTime startTime= result.getObject("startTime", LocalTime.class);
                    LocalTime endTime=result.getObject("endTime", LocalTime.class);
                    Shift shift = new Shift(result.getString("shiftName"),doctor,date,startTime,endTime);
                    shift.setShiftId(result.getString("shiftId"));
                    shifts.add(shift);
                }
    		}
    	} catch (SQLException e) {
    		e.printStackTrace();
    	}
    	return shifts;
    }
    
    
}