package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import conexion.DatabaseConnection;
import modelo.producto;

public class ProductoDAO {

	public void insertar(producto p) throws SQLException {
        String sql = "INSERT INTO productos (cliente, producto, marca, color, cantidad, precio_unitario, precio_total) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getCliente());
            pstmt.setString(2, p.getProducto());
            pstmt.setString(3, p.getMarca());
            pstmt.setString(4, p.getColor());
            pstmt.setInt(5, p.getCantidad());
            pstmt.setDouble(6, p.getPrecioUnitario());
            pstmt.setDouble(7, p.getPrecioTotal());
            pstmt.executeUpdate();
        }
    }

    public List<producto> listar() throws SQLException {
        List<producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                producto p = new producto();
                p.setId(rs.getInt("id"));
                p.setCliente(rs.getString("cliente"));
                p.setProducto(rs.getString("producto"));
                p.setMarca(rs.getString("referencia"));
                p.setColor(rs.getString("color"));
                p.setCantidad(rs.getInt("cantidad"));
                p.setPrecioUnitario(rs.getDouble("precioUnitario"));
                p.setPrecioTotal(rs.getDouble("precioTotal"));
                lista.add(p);
            }
        }
        return lista;
    }

    public void actualizar(producto p) throws SQLException {
        String sql = "UPDATE productos SET cliente=?, producto=?, cantidad=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getCliente());
            pstmt.setString(2, p.getProducto());
            pstmt.setInt(3, p.getCantidad());
            pstmt.setInt(4, p.getId());
            pstmt.executeUpdate();
        }
    }

    // DELETE
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM productos WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}
