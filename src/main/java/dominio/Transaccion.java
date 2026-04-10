package dominio;

import java.time.LocalDate;

public abstract class Transaccion {
    protected Long      id;
    protected String    descripcion;
    protected Double    monto;
    protected LocalDate fecha;
    protected Categoria categoria;
    
     public Transaccion(String descripcion, Double monto,
                       LocalDate fecha, Categoria categoria) {
        this.descripcion = descripcion;
        this.monto       = monto;
        this.fecha       = fecha;
        this.categoria   = categoria;
    }
     
    public abstract Double calcularImpacto();
    public abstract String getTipo();
    
    public Long      getId()          { return id; }
    public void      setId(Long id)   { this.id = id; }
    public String    getDescripcion() { return descripcion; }
    public Double    getMonto()       { return monto; }
    public LocalDate getFecha()       { return fecha; }
    public Categoria getCategoria()   { return categoria; }
    
    @Override
    public String toString() {
        return String.format("[%s] %s | %s | %.2f",
                getTipo(), descripcion, fecha, monto);
    }
}
