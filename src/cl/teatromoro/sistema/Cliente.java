
package cl.teatromoro.sistema;

public class Cliente {
    private int id;
    private String nombre;
    private String tipo; // Puede ser "General", "Estudiante", "Tercera Edad"
    
    public Cliente(int id, String nombre, String tipo){
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
    }
    
    public int getId(){ return id;}
    public String getNombre(){return nombre; }
    public String getTipo(){ return tipo; }
    
    @Override
    public String toString(){
        return "Cliente{" + "id=" + id + ", nombre='" + nombre + "', tipo='" + tipo + "'}";
    }
}
