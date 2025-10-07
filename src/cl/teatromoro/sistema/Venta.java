
package cl.teatromoro.sistema;

import java.time.LocalDate;

public class Venta {
    private int idVenta;
    private int idCliente;
    private String numeroAsiento;
    private LocalDate fecha;
    private double montoTotal;
    
    public Venta(int idVenta, int idCliente, String numeroAsiento, double montoTotal){
        this.idVenta = idVenta;
        this.idCliente = idCliente;
        this.numeroAsiento = numeroAsiento;
        this.fecha = LocalDate.now(); // Fecha actual de la venta
        this.montoTotal = montoTotal;
    }
    
    public int getIdVenta(){ return idVenta; }
    
    @Override
    public String toString(){
        return "Venta{" + "id=" + idVenta + ", idCliente=" + idCliente +
                ", asiento='" + numeroAsiento + "', fecha=" + fecha +
                ", monto=" + montoTotal + '}';
    }
}
