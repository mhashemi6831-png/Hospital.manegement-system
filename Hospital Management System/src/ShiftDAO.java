import java.sql.*;

public class ShiftDAO {

    public boolean addShift(Shift shift) {
        String sql = "INSERT INTO Shift (shiftId, shiftName, doctor, date) VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, shift.getShiftId());
            statement.setString(2, shift.getShiftName());
            statement.setString(3, shift.getDoctor().getName());
            statement.setDate(4, java.sql.Date.valueOf(shift.getDate()));
            statement.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}