package datos;

import dominio.Credito;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CreditoDao {

    private static final String SQL_SELECT =
        "SELECT cred_id, cred_cliente, cred_valor, cred_tasa, cred_tiempo, cred_fecha FROM credito";

    private static final String SQL_SELECT_BY_ID =
        "SELECT cred_id, cred_cliente, cred_valor, cred_tasa, cred_tiempo, cred_fecha FROM credito WHERE cred_id = ?";

    private static final String SQL_INSERT =
        "INSERT INTO credito(cred_cliente, cred_valor, cred_tasa, cred_tiempo, cred_fecha) VALUES(?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
        "UPDATE credito SET cred_cliente=?, cred_valor=?, cred_tasa=?, cred_tiempo=?, cred_fecha=? WHERE cred_id=?";

    private static final String SQL_DELETE =
        "DELETE FROM credito WHERE cred_id = ?";

    public List<Credito> listar() {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Credito> creditos = new ArrayList<>();
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_SELECT);
            rs = stmt.executeQuery();
            while (rs.next()) {
                Credito credito = new Credito(
                    rs.getInt("cred_id"),
                    rs.getInt("cred_cliente"),
                    rs.getDouble("cred_valor"),
                    rs.getFloat("cred_tasa"),
                    rs.getInt("cred_tiempo"),
                    rs.getDate("cred_fecha")
                );
                creditos.add(credito);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return creditos;
    }

    public Credito encontrar(Credito credito) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_SELECT_BY_ID);
            stmt.setInt(1, credito.getCredId());
            rs = stmt.executeQuery();
            rs.absolute(1);
            credito.setCredCliente(rs.getInt("cred_cliente"));
            credito.setCredValor(rs.getDouble("cred_valor"));
            credito.setCredTasa(rs.getFloat("cred_tasa"));
            credito.setCredTiempo(rs.getInt("cred_tiempo"));
            credito.setCredFecha(rs.getDate("cred_fecha"));
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return credito;
    }

    public int insertar(Credito credito) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_INSERT);
            stmt.setInt(1, credito.getCredCliente());
            stmt.setDouble(2, credito.getCredValor());
            stmt.setFloat(3, credito.getCredTasa());
            stmt.setInt(4, credito.getCredTiempo());
            stmt.setDate(5, new java.sql.Date(credito.getCredFecha().getTime()));
            rows = stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return rows;
    }

    // Necesario para obtener el ID generado y asociar los detalles
    public int insertarRetornandoId(Credito credito) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        int idGenerado = 0;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, credito.getCredCliente());
            stmt.setDouble(2, credito.getCredValor());
            stmt.setFloat(3, credito.getCredTasa());
            stmt.setInt(4, credito.getCredTiempo());
            stmt.setDate(5, new java.sql.Date(credito.getCredFecha().getTime()));
            stmt.executeUpdate();
            rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                idGenerado = rs.getInt(1);
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(rs);
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return idGenerado;
    }

    public int actualizar(Credito credito) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_UPDATE);
            stmt.setInt(1, credito.getCredCliente());
            stmt.setDouble(2, credito.getCredValor());
            stmt.setFloat(3, credito.getCredTasa());
            stmt.setInt(4, credito.getCredTiempo());
            stmt.setDate(5, new java.sql.Date(credito.getCredFecha().getTime()));
            stmt.setInt(6, credito.getCredId());
            rows = stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        } finally {
            Conexion.close(stmt);
            Conexion.close(conn);
        }
        return rows;
    }

    public int eliminar(Credito credito) {
        Connection conn = null;
        PreparedStatement stmt = null;
        int rows = 0;
        try {
            conn = Conexion.getConnection();
            stmt = conn.prepareStatement(SQL_DELETE);
            stmt.setInt(1, credito.getCredId());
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