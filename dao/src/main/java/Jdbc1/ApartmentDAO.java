package Jdbc1;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApartmentDAO {

    private final DataSource dataSource = DB.getDataSource();

    public void insert(Apartment a) throws SQLException {
        String sql = "INSERT INTO Apartment (district, address, area, rooms, price) VALUES (?,?,?,?,?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, a.getDistrict());
            ps.setString(2, a.getAddress());
            ps.setDouble(3, a.getArea());
            ps.setInt(4, a.getRooms());
            ps.setDouble(5, a.getPrice());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    a.setId(keys.getInt(1));
                }
            }
        }
    }

    public List<Apartment> findAll() throws SQLException {
        String sql = "SELECT * FROM Apartment";
        List<Apartment> list = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Apartment> getByPriceRange(double minPrice, double maxPrice) throws SQLException {
        String sql = "SELECT * " +
                "FROM Apartment WHERE price BETWEEN ? AND ?";
        List<Apartment> list = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, minPrice);
            ps.setDouble(2, maxPrice);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public List<Apartment> getByArea(double minArea) throws SQLException {
        String sql = "SELECT * " +
                "FROM Apartment WHERE area >= ?";
        List<Apartment> list = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, minArea);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    public Apartment findById(int id) throws SQLException {
        String sql = "SELECT * FROM Apartment WHERE id=?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public void update(Apartment a) throws SQLException {
        String sql = "UPDATE Apartment SET district=?, address=?, area=?, rooms=?, price=? WHERE id=?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, a.getDistrict());
            ps.setString(2, a.getAddress());
            ps.setDouble(3, a.getArea());
            ps.setInt(4, a.getRooms());
            ps.setDouble(5, a.getPrice());
            ps.setInt(6, a.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Apartment WHERE id=?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Apartment mapRow(ResultSet rs) throws SQLException {
        Apartment a = new Apartment();
        a.setId(rs.getInt("id"));
        a.setDistrict(rs.getString("district"));
        a.setAddress(rs.getString("address"));
        a.setArea(rs.getDouble("area"));
        a.setRooms(rs.getInt("rooms"));
        a.setPrice(rs.getDouble("price"));
        return a;
    }
}
