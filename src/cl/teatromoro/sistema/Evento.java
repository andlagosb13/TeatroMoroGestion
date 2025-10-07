
package cl.teatromoro.sistema;

import java.util.ArrayList;
import java.util.List;

public class Evento {
    private int idEvento;
    private String nombre;
    private List<Venta> ventasAsociadas; // Lista anidada de ventas
    
    public Evento(int idEvento, String nombre){
        this.idEvento = idEvento;
        this.nombre = nombre;
        this.ventasAsociadas = new ArrayList<>(); 
    }
    
    public void agregarVenta(Venta venta){
        this.ventasAsociadas.add(venta);
    }
    
    public String getNombre(){ return nombre;}
    public List<Venta> getVentasAsociadas(){ return ventasAsociadas;}
    
    @Override
    public String toString(){
        return "Evento{" + "id=" + idEvento + ", nombre='" + nombre +
                "',totalVentas=" + ventasAsociadas.size() + '}';
    }
}
