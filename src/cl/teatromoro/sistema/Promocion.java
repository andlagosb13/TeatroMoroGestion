
package cl.teatromoro.sistema;

public class Promocion {
    private String tipoCliente; // "Estudiante", "Tercera Edad"
    private double porcentajeDescuento; // 
    
    public Promocion(String tipoCliente, double porcentajeDescuento){
        this.tipoCliente = tipoCliente;
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
    public String getTipoCliente() { return tipoCliente;}
    public double getPorcentajeDescuento(){ return porcentajeDescuento; }
}
