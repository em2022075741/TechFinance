package infraestructura.persistencia;

import aplicacion.IBudgetRepository;
import dominio.Categoria;
import dominio.Transaccion;
import dominio.Transferencia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class MySQLBudgetRepository implements IBudgetRepository {
        
        private Transaccion mapRow(ResultSet rs) throws SQLException {
        String tipo          = rs.getString("tipo");
        String descripcion   = rs.getString("descripcion");
        double monto         = rs.getDouble("monto");
        java.time.LocalDate fecha = rs.getDate("fecha").toLocalDate();
        Categoria categoria  = new Categoria(0, rs.getString("categoria"));
        String cuentaOrigen  = rs.getString("cuenta_origen");
        String cuentaDestino = rs.getString("cuenta_destino");

        Transaccion t = TransactionFactory.create(tipo, descripcion, monto,
                fecha, categoria, cuentaOrigen, cuentaDestino);
        t.setId(rs.getLong("id"));
        return t;
    }

    @Override
    public void guardar(Transaccion t) {
        String sql = "INSERT INTO transacciones " +
                "(descripcion, monto, fecha, tipo, categoria_id, " +
                "cuenta_origen, cuenta_destino) " +
                "VALUES (?, ?, ?, ?, " +
                "(SELECT id FROM categorias WHERE nombre = ?), ?, ?)";

        try (Connection conn = DatabaseConnection.getInstance();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getDescripcion());
            ps.setDouble(2, t.getMonto());
            ps.setDate(3, Date.valueOf(t.getFecha()));
            ps.setString(4, t.getTipo());
            ps.setString(5, t.getCategoria().getNombre());

            if (t instanceof Transferencia tr) {
                ps.setString(6, tr.getCuentaOrigen());
                ps.setString(7, tr.getCuentaDestino());
            } else {
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.VARCHAR);
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Transaccion> obtenerTodas() {
        return ejecutarConsulta("SELECT * FROM v_historial");
    }

    @Override
    public List<Transaccion> obtenerPorTipo(String tipo) {
        return ejecutarConsultaFiltrada(
                "SELECT * FROM v_historial WHERE tipo = ?", tipo);
    }

    @Override
    public List<Transaccion> obtenerPorCategoria(Categoria categoria) {
        return ejecutarConsultaFiltrada(
                "SELECT * FROM v_historial WHERE categoria = ?",
                categoria.getNombre());
    }

    @Override
    public Double getSaldoActual() {
        String sql = "SELECT SUM(" +
                "  CASE tipo " +
                "    WHEN 'INGRESO' THEN monto " +
                "    WHEN 'EGRESO'  THEN -monto " +
                "    ELSE 0 " +
                "  END) AS saldo " +
                "FROM transacciones";

        try (Connection conn = DatabaseConnection.getInstance();
             Statement st  = conn.createStatement();
             ResultSet rs  = st.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getDouble("saldo");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    private List<Transaccion> ejecutarConsulta(String sql) {
        List<Transaccion> lista = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getInstance();
             Statement st  = conn.createStatement();
             ResultSet rs  = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    private List<Transaccion> ejecutarConsultaFiltrada(String sql, String param) {
        List<Transaccion> lista = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getInstance();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, param);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
