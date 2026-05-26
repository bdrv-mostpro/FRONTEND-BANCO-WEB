package datos;

import dominio.DetalleCredito;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleCreditoDao {

    private static final String SQL_SELECT = 
        "SELECT detalle_id, detalle_credito_id, detalle_num_cuota, detalle_valor_mensual, " +
        "detalle_interes, detalle_capital, detalle_deuda_total, detalle_fecha_registro FROM detalle_credito";

    private static final String SQL_SELECT_BY_ID = 
        "SELECT detalle_id, detalle_credito_id, detalle_num_cuota, detalle_valor_mensual, " +
        "detalle_interes, detalle_capital, detalle_deuda_total, detalle_fecha_registro " +
        "FROM detalle_credito WHERE detalle_id = ?";

    private static final String SQL_SELECT_BY_CREDITO = 
        "SELECT detalle_id, detalle_credito_id, detalle_num_cuota, detalle_valor_mensual, " +
        "detalle_interes, detalle_capital, detalle_deuda_total, detalle_fecha_registro " +
        "FROM detalle_credito WHERE detalle_credito_id = ?";

    private static final String SQL_INSERT = 
        "INSERT INTO detalle_credito(detalle_credito_id, detalle_num_cuota, detalle_valor_mensual, " +
        "detalle_interes, detalle_capital, detalle_deuda_total, detalle_fecha_registro) VALUES(?,?,?,?,?,?,?)";

    private static final String SQL_DELETE = 
        "DELETE FROM detalle_credito WHERE detalle_id = ?";

    public List<DetalleCredito> listar() {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<DetalleCredito> detalles = new ArrayList<>();
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_SELECT);
            rs = stmt.executeQuery();
            while (rs.next()) {
                DetalleCredito d = new DetalleCredito(
                    rs.getInt("detalle_id"),
                    rs.getInt("detalle_credito_id"),
                    rs.getInt("detalle_num_cuota"),
                    rs.getDouble("detalle_valor_mensual"),
                    rs.getFloat("detalle_interes"),
                    rs.getFloat("detalle_capital"),
                    rs.getDouble("detalle_deuda_total"),
                    rs.getDate("detalle_fecha_registro")
                );
                detalles.add(d);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return detalles;
    }

    // Listar detalles por crédito (muy útil para mostrar la tabla de amortización)
    public List<DetalleCredito> listarPorCredito(int creditoId) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<DetalleCredito> detalles = new ArrayList<>();
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_SELECT_BY_CREDITO);
            stmt.setInt(1, creditoId);
            rs = stmt.executeQuery();
            while (rs.next()) {
                DetalleCredito d = new DetalleCredito(
                    rs.getInt("detalle_id"),
                    rs.getInt("detalle_credito_id"),
                    rs.getInt("detalle_num_cuota"),
                    rs.getDouble("detalle_valor_mensual"),
                    rs.getFloat("detalle_interes"),
                    rs.getFloat("detalle_capital"),
                    rs.getDouble("detalle_deuda_total"),
                    rs.getDate("detalle_fecha_registro")
                );
                detalles.add(d);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return detalles;
    }

    public int insertar(DetalleCredito detalle) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_INSERT);
            stmt.setInt(1, detalle.getDetalleCreditoId());
            stmt.setInt(2, detalle.getDetalleNumCuota());
            stmt.setDouble(3, detalle.getDetalleValorMensual());
            stmt.setFloat(4, detalle.getDetalleInteres());
            stmt.setFloat(5, detalle.getDetalleCapital());
            stmt.setDouble(6, detalle.getDetalleDeudaTotal());
            stmt.setDate(7, new java.sql.Date(detalle.getDetalleFechaRegistro().getTime()));

            rows = stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return rows;
    }

    public int eliminar(DetalleCredito detalle) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_DELETE);
            stmt.setInt(1, detalle.getDetalleId());

            rows = stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return rows;
    }
}