package infraestructura.ui;

import aplicacion.BudgetService;
import dominio.Categoria;
import dominio.Egreso;
import dominio.Ingreso;
import dominio.Transaccion;
import dominio.Transferencia;

import java.time.LocalDate;
import java.util.List;


public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    public String ejecutarRegistro(String descripcion,
                                   Double monto,
                                   LocalDate fecha,
                                   String tipo,
                                   Categoria categoria,
                                   String cuentaOrigen,
                                   String cuentaDestino) {
        try {
            Transaccion transaccion = switch (tipo.toUpperCase()) {
                case "INGRESO" ->
                    new Ingreso(descripcion, monto, fecha, categoria);
                case "EGRESO" ->
                    new Egreso(descripcion, monto, fecha, categoria);
                case "TRANSFERENCIA" -> {
                    if (cuentaOrigen == null || cuentaDestino == null ||
                        cuentaOrigen.isBlank() || cuentaDestino.isBlank()) {
                        throw new IllegalArgumentException(
                            "Debe indicar cuenta origen y destino.");
                    }
                    yield new Transferencia(descripcion, monto, fecha,
                            categoria, cuentaOrigen, cuentaDestino);
                }
                default -> throw new IllegalArgumentException(
                            "Tipo de transaccion no valido.");
            };

            budgetService.registrarMovimiento(transaccion);
            return "Transaccion registrada exitosamente.";

        } catch (Exception e) {
            return "Error al registrar: " + e.getMessage();
        }
    }

    public List<Transaccion> obtenerHistorial() {
        return budgetService.obtenerHistorialCompleto();
    }

    public List<Transaccion> obtenerHistorialFiltrado(String tipo,
                                                       Categoria categoria) {
        if (tipo != null && !tipo.isBlank() && !tipo.equalsIgnoreCase("TODOS")) {
            return budgetService.filtrarPorTipo(tipo);
        }
        if (categoria != null) {
            return budgetService.filtrarPorCategoria(categoria);
        }
        return budgetService.obtenerHistorialCompleto();
    }

    public Double obtenerSaldoActual() {
        return budgetService.calcularSaldoTotal();
    }    
}
