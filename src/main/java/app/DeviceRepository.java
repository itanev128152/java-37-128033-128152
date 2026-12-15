package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DeviceRepository {
    private Connection conn;

    public DeviceRepository(Connect db) {
        this.conn = db.getConnection();
    }
    
    public List<Device> getAll() throws SQLException{
        String sql = """
            SELECT * FROM Devices ORDER BY name, price
        """;
        
        List<Device> devices = new ArrayList<>();
        try(PreparedStatement stmt = conn.prepareStatement(sql)){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                devices.add(readDevice(rs));
            }
        }
        
        return devices;
    }
    
//    probably works
    public List<Device> searchByX(String x) throws SQLException{
        String sql = """
                     SELECT * FROM Devices WHERE X = ? ORDER BY name
        """;
        List<Device> devices = new ArrayList<>();
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, x);
            
            try(ResultSet rs = stmt.executeQuery()) {
                devices.add(readDevice(rs));
            }
        }
        
        return devices;
    }
    
    public void insert(Device device) throws SQLException {
        String sql = """
                     INSERT INTO Devices (customer, name, serial, problem, status, price)
                     VALUES (?,?,?,?,?,?)
        """;
        
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, device.getCustomer());
            stmt.setString(2, device.getName());
            stmt.setString(3, device.getSerial());
            stmt.setString(4, device.getProblem());
            stmt.setString(5, device.getStatus());
            stmt.setDouble(6, device.getPrice());
            
            stmt.executeUpdate();
        }
    }
    
    public void update(Device device) throws SQLException{
        String sql = """
                     UPDATE Devices SET
                     customer = ?, name = ?, serial = ?,
                     problem = ?, status = ?, price = ?
                     WHERE id = ?
        """;
        
        try(PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, device.getCustomer());
            stmt.setString(2, device.getName());
            stmt.setString(3, device.getSerial());
            stmt.setString(4, device.getProblem());
            stmt.setString(5, device.getStatus());
            stmt.setDouble(6, device.getPrice());
            stmt.setInt(7, device.getId());
            
            stmt.executeUpdate();
        }
    }
    
    public void delete(Device device) throws SQLException{
        String sql = "DELETE FROM Devices WHERE id = ?";
        
        try(PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, device.getId());
            
            stmt.executeUpdate();
        }
    }
    
    private Device readDevice(ResultSet rs) throws SQLException {
        return new Device(
                rs.getInt("id"),
                rs.getString("customer"),
                rs.getString("name"),
                rs.getString("serial"),
                rs.getString("problem"),
                rs.getString("status"),
                rs.getDouble("price")
        );
    }
}
