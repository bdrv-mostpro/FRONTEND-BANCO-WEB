package datos;

import dominio.Cuenta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CuentaDao {

    private static final String SQL_SELECT = 
        "SELECT cta_id, cta_cliente, cta_tipo, cta_numero, cta_registro FROM cuenta";

    private static final String SQL_SELECT_BY_ID = 
        "SELECT cta_id, cta_cliente, cta_tipo, cta_numero, cta_registro FROM cuenta WHERE cta_id = ?";

    private static final String SQL_INSERT = 
        "INSERT INTO cuenta(cta_cliente, cta_tipo, cta_numero, cta_registro) VALUES(?, ?, ?, ?)";

    private static final String SQL_UPDATE = 
        "UPDATE cuenta SET cta_cliente=?, cta_tipo=?, cta_numero=?, cta_registro=? WHERE cta_id=?";

    private static final String SQL_DELETE = 
        "DELETE FROM cuenta WHERE cta_id = ?";

    public List<Cuenta> listar() {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Cuenta cuenta = null;
        List<Cuenta> cuentas = new ArrayList<>();
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_SELECT);
            rs = stmt.executeQuery();
            while (rs.next()) {
                int ctaId = rs.getInt("cta_id");
                int ctaCliente = rs.getInt("cta_cliente");
                String ctaTipo = rs.getString("cta_tipo");
                String ctaNumero = rs.getString("cta_numero");
                Date ctaRegistro = rs.getDate("cta_registro");

                cuenta = new Cuenta(ctaId, ctaCliente, ctaTipo, ctaNumero, ctaRegistro);
                cuentas.add(cuenta);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return cuentas;
    }

    public Cuenta encontrar(Cuenta cuenta) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_SELECT_BY_ID);
            stmt.setInt(1, cuenta.getCtaId());
            rs = stmt.executeQuery();
            rs.absolute(1);

            cuenta.setCtaCliente(rs.getInt("cta_cliente"));
            cuenta.setCtaTipo(rs.getString("cta_tipo"));
            cuenta.setCtaNumero(rs.getString("cta_numero"));
            cuenta.setCtaRegistro(rs.getDate("cta_registro"));

        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return cuenta;
    }

    public int insertar(Cuenta cuenta) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_INSERT);
            stmt.setInt(1, cuenta.getCtaCliente());
            stmt.setString(2, cuenta.getCtaTipo());
            stmt.setString(3, cuenta.getCtaNumero());
            stmt.setDate(4, new java.sql.Date(cuenta.getCtaRegistro().getTime()));

            rows = stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return rows;
    }

    public int actualizar(Cuenta cuenta) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_UPDATE);
            stmt.setInt(1, cuenta.getCtaCliente());
            stmt.setString(2, cuenta.getCtaTipo());
            stmt.setString(3, cuenta.getCtaNumero());
            stmt.setDate(4, new java.sql.Date(cuenta.getCtaRegistro().getTime()));
            stmt.setInt(5, cuenta.getCtaId());

            rows = stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return rows;
    }

    public int eliminar(Cuenta cuenta) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_DELETE);
            stmt.setInt(1, cuenta.getCtaId());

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