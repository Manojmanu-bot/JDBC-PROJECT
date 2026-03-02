package daoimpl;

import dao.VehicleDAO;
import model.Vehicle;
import com.acharya.jdbc.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAOImpl implements VehicleDAO {

    @Override
    public void addVehicle(Vehicle vehicle) {
        try (Connection conn = ConnectionFactory.getConnection()) {
            String sql = "INSERT INTO vehicle(owner_name, vehicle_type, registration_number) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, vehicle.getOwnerName());
            ps.setString(2, vehicle.getVehicleType());
            ps.setString(3, vehicle.getRegistrationNumber());
            ps.executeUpdate();
            System.out.println("Vehicle added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> list = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection()) {
            String sql = "SELECT * FROM vehicle";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Vehicle v = new Vehicle();
                v.setVehicleId(rs.getInt("vehicle_id"));
                v.setOwnerName(rs.getString("owner_name"));
                v.setVehicleType(rs.getString("vehicle_type"));
                v.setRegistrationNumber(rs.getString("registration_number"));
                list.add(v);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
