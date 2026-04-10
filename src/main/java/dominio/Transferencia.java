package dominio;

import java.time.LocalDate;

public class Transferencia extends Transaccion {
    private final String cuentaOrigen;
    private final String cuentaDestino;

public Transferencia(String descripcion,Double monto,LocalDate fecha,Categoria categoria,String cuentaOrigen,String cuentaDestino) {
    super(descripcion, monto, fecha, categoria);
    this.cuentaOrigen = cuentaOrigen;
    this.cuentaDestino = cuentaDestino;
}
    
    @Override
    public Double calcularImpacto() {
        return 0.0;
    }

    @Override
    public String getTipo() {
        return "TRANSFERENCIA";
    }

    public String getCuentaOrigen()  { return cuentaOrigen; }
    public String getCuentaDestino() { return cuentaDestino; }

    @Override
    public String toString() {
        return String.format("[TRANSFERENCIA] %s | %s -> %s | %.2f",
                descripcion, cuentaOrigen, cuentaDestino, monto);
    }
}
