package dominio;

import java.time.LocalDate;

public class Egreso extends Transaccion {

    public Egreso(String descripcion, Double monto, LocalDate fecha, Categoria categoria) {
        super(descripcion, monto, fecha, categoria);
    }
    
    @Override
    public Double calcularImpacto() {
        return -monto;
    }

    @Override
    public String getTipo() {
        return "EGRESO";
    }
}
