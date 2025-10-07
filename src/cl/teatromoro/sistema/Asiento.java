
package cl.teatromoro.sistema;

public class Asiento {
    private String numero;
    private boolean disponible;
    
    public Asiento(String numero){
        this.numero = numero;
        this.disponible = true; // Todos los asientos empiezan como disponibles
    }
     public String getNumero(){return numero; }
     public boolean isDisponible(){ return disponible; }
     public void setDisponible(boolean disponible) { this.disponible = disponible; }
     
     @Override
     public String toString(){
         return "Asiento{" + "numero='" + numero + "', disponible=" + disponible + '}';
     }
}
