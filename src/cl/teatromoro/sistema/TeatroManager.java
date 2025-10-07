
package cl.teatromoro.sistema;

import java.util.ArrayList;
import java.util.List;

public class TeatroManager {
    
    private Cliente[] clientes;
    private Asiento[] asientos;
    private Venta[] ventas;
    
    private List<Evento> eventos;
    private List<Promocion> promociones;
    
    private int numClientes = 0;
    private int numVentas = 0;
    private static int nextVentaId = 1;
    private static int nextClienteId = 1;
    
    private static final double PRECIO_BASE_ENTRADA = 25000.0;
    
    public TeatroManager(int capacidadClientes, int capacidadAsientos, int capacidadVentas){
        // Inicializamos los arreglos con una capacidad maxima
        clientes = new Cliente[capacidadClientes];
        asientos = new Asiento[capacidadAsientos];
        ventas = new Venta[capacidadVentas];
        
        // Inicializamos las Listas
        eventos = new ArrayList<>();
        promociones = new ArrayList<>();
        
        // Datos iniciales
        inicializarAsientos();
        inicializarPromociones();
    }
    private void inicializarAsientos(){
        for (int i = 0; i < asientos.length; i++){
            asientos[i] = new Asiento("A" + (i + 1));
        }
    }
    
    private void inicializarPromociones(){
        promociones.add(new Promocion("Estudiante", 0.10)); // 10%
        promociones.add(new Promocion("Tercera Edad", 0.15)); // 15%
    }
    
    public boolean venderEntrada(int idCliente, String numeroAsiento, Evento evento){
        // Validacion de entrada y Referencias cruzadas
        Cliente cliente = buscarClientePorId(idCliente);
        if (cliente == null){
            System.out.println("Error: Cliente con ID " + idCliente + "no encontrado.");
            return false;
        }
        
        Asiento asiento = buscarAsientoPorNumero(numeroAsiento);
        if (asiento == null){
            System.out.println("Error: Asiento " + numeroAsiento + " no existe.");
            return false;
        }
        
        if (!asiento.isDisponible()){
            System.out.println("Error: El asiento " + numeroAsiento + " ya esta ocupado.");
            return false;
        }
        
        // Aplicar descuentos y promociones
        double precioFinal = PRECIO_BASE_ENTRADA;
            for (Promocion promo : promociones){
                if (promo.getTipoCliente().equals(cliente.getTipo())){
                    precioFinal -= PRECIO_BASE_ENTRADA * promo.getPorcentajeDescuento();
                    System.out.println("Descuento de " + (promo.getPorcentajeDescuento()*100) + "% aplicado a " + cliente.getNombre());
                    break;
                }
            }
            
            // Registrar la venta en el arreglo de ventas
            Venta nuevaVenta = new Venta(nextVentaId++, idCliente, numeroAsiento, precioFinal);
            if (numVentas < ventas.length){
                ventas[numVentas++] = nuevaVenta;
                
                // Añadir la venta a la lista anidada del evento
                evento.agregarVenta(nuevaVenta);
                
                // Actualizar estado del asiento
                asiento.setDisponible(false);
                
                System.out.println("Venta exitosa: " + nuevaVenta + " para el evento " + evento.getNombre());
                return true;
            }else{
                System.out.println("Error: No hay mas capacidad para registrar ventas.");
                return false;
            }
    }
    // Adicion de un cliente
    public boolean agregarCliente(String nombre, String tipo){
        // Validacion de entrada
        if (nombre == null || nombre.trim().isEmpty() || tipo == null){
            System.out.println("Error: Datos del cliente invalidos.");
            return false;
        }
        
        if (numClientes < clientes.length){
            Cliente nuevoCliente = new Cliente(nextClienteId++, nombre, tipo);
            clientes[numClientes++] = nuevoCliente;
            System.out.println("Cliente agregado: " + nuevoCliente);
            return true;
        }else{
            System.out.println("Error: Capacidad maxima de clientes alcanzada.");
            return false;
        }
    }
    
    // Elimicacion de un cliente
    public boolean eliminarCliente(int idCliente){
        int indiceEncontrado = -1;
        for (int i = 0; i < numClientes; i++){
            if (clientes[i].getId() == idCliente){
                indiceEncontrado = i;
                break;
            }
        }
        
        if (indiceEncontrado != -1){
            for (int i = indiceEncontrado; i < numClientes - 1; i++){
                clientes[i] = clientes[i + 1];
            }
            clientes[numClientes - 1] = null; // Limpiar la ultima posicion
            numClientes--;
            System.out.println("Cliente con ID " + idCliente + " eliminado.");
            return true;
        }else{
            System.out.println("Error: No se encontro cliente para eliminar con ID " + idCliente);
            return false;
        }
    }
    
    // Actualizacion de un cliente
    public boolean actualizarCliente(int id, String nuevoNombre, String nuevoTipo){
        Cliente cliente = buscarClientePorId(id);
        if (cliente != null){
            cliente = new Cliente(id, nuevoNombre, nuevoTipo);
            System.out.println("Cliente actualizado: " + cliente);
            return true;
        }
        System.out.println("Error: No se pudo actualizar el cliente con ID " + id);
        return false;
    }
    public Cliente buscarClientePorId(int id){
        for (int i = 0; i < numClientes; i++){
            if (clientes[i].getId() == id){
                return clientes[i];
            }
        }
        return null;
    }
    
    public Asiento buscarAsientoPorNumero(String numero){
        for (Asiento asiento : asientos){
            if (asiento.getNumero().equalsIgnoreCase(numero)){
                return asiento;
            }
        }
        return null;
    }
    
    public void agregarEvento(Evento evento){
        this.eventos.add(evento);
    }
    
    public void mostrarAsientosDisponibles(){
        System.out.println("\n--- Estado de los asientos ---");
        for (Asiento asiento : asientos){
            if (asiento.isDisponible()){
                System.out.print(asiento.getNumero() + " (Libre) | ");
            }
        }
        System.out.println();
    }
    
    public void mostrarVentasDelEvento(Evento evento){
        System.out.println("\n--- Ventas para el evento: " + evento.getNombre() + " ---");
        for(Venta v : evento.getVentasAsociadas()){
            System.out.println(v);
        }
    }
}
