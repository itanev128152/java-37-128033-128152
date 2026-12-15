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
            SELECT * FROM Device ORDER BY name, price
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
                     SELECT * FROM WHERE X = ? ORDER BY name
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
