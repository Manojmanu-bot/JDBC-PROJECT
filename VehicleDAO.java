package dao;

import model.Vehicle;
import java.util.List;

public interface VehicleDAO {

    void addVehicle(Vehicle vehicle);
    List<Vehicle> getAllVehicles();
}
