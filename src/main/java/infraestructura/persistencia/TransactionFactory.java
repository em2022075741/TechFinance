package infraestructura.persistencia;

import dominio.Categoria;
import dominio.Egreso;
import dominio.Ingreso;
import dominio.Transferencia;
import dominio.Transaccion;
import java.time.LocalDate;


public class TransactionFactory {
    public static Transaccion create(String tipo,
                                     String descripcion,
                                     Double monto,
                                     LocalDate fecha,
                                     Categoria categoria,
                                     String cuentaOrigen,
                                     String cuentaDestino) {
        
        return switch (tipo.toUpperCase()) {
            case "INGRESO" -> new Ingreso(descripcion, monto, fecha, categoria);
            case "EGRESO"  -> new Egreso(descripcion, monto, fecha, categoria);
            case "TRANSFERENCIA" -> {
                // Validaciones
                if (cuentaOrigen == null || cuentaOrigen.isBlank()) {
                    throw new IllegalArgumentException("Cuenta de origen requerida");
                }
                if (cuentaDestino == null || cuentaDestino.isBlank()) {
                    throw new IllegalArgumentException("Cuenta de destino requerida");
                }
                yield new Transferencia(descripcion, monto, fecha, categoria, 
                                       cuentaOrigen, cuentaDestino);
            }
            default -> throw new IllegalArgumentException("Tipo desconocido: " + tipo);
        };
    }
}
