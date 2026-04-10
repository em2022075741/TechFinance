package aplicacion;

import dominio.Categoria;
import dominio.Transaccion;
import java.util.List;


public interface IBudgetRepository {
    void              guardar(Transaccion t);
    List<Transaccion> obtenerTodas();
    List<Transaccion> obtenerPorTipo(String tipo);
    List<Transaccion> obtenerPorCategoria(Categoria categoria);
    Double            getSaldoActual();
}
