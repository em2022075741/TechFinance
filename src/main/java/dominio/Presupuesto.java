package dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Presupuesto {
    private final List<Transaccion> transacciones;

    public Presupuesto() {
        this.transacciones = new ArrayList<>();
    }

    public void agregarTransaccion(Transaccion t) {
        if (t != null) {
            this.transacciones.add(t);
        }
    }

    public Double calcularSaldo() {
        return transacciones.stream()
                .mapToDouble(Transaccion::calcularImpacto)
                .sum();
    }

    public List<Transaccion> getTransacciones() {
        return Collections.unmodifiableList(transacciones);
    }

    public List<Transaccion> filtrarPorTipo(String tipo) {
        return transacciones.stream()
                .filter(t -> t.getTipo().equalsIgnoreCase(tipo))
                .collect(Collectors.toList());
    }

    public List<Transaccion> filtrarPorCategoria(Categoria categoria) {
        return transacciones.stream()
                .filter(t -> t.getCategoria().getNombre()
                              .equalsIgnoreCase(categoria.getNombre()))
                .collect(Collectors.toList());
    }

    public int totalMovimientos() {
        return transacciones.size();
    }
}
