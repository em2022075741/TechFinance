package aplicacion;

import dominio.Categoria;
import dominio.Transaccion;
import java.util.List;


public class BudgetService {
    private final IBudgetRepository repository;

    public BudgetService(IBudgetRepository repository) {
        this.repository = repository;
    }

    public void registrarMovimiento(Transaccion t) {
        if (t.getMonto() > 0) {
            repository.guardar(t);
        }
    }

    public Double calcularSaldoTotal() {
        return repository.getSaldoActual();
    }

    public List<Transaccion> obtenerHistorialCompleto() {
        return repository.obtenerTodas();
    }

    public List<Transaccion> filtrarPorTipo(String tipo) {
        return repository.obtenerPorTipo(tipo);
    }

    public List<Transaccion> filtrarPorCategoria(Categoria categoria) {
        return repository.obtenerPorCategoria(categoria);
    }
}
