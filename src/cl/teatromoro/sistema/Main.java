
package cl.teatromoro.sistema;


public class Main {

    public static void main(String[] args) {
        System.out.println("### INICIANDO SISTEMA DE GESTION DEL TEATRO MORO ###");
        
        // 1. inicializamos el gestor del teatro con capacidades definidas
        TeatroManager manager = new TeatroManager(50, 20, 100); // 50 clientes, 20 asientos, 100 ventas
        
        // 2. Evento de prueba
        Evento obraDeTeatro = new Evento(1, "La Casa de los Espiritus");
        System.out.println("\nEvento creado: " + obraDeTeatro.getNombre());
        
        // 3. agregando clientes para prueba
        System.out.println("\n--- Registrando Clientes ---");
        manager.agregarCliente("Agustina Farias", "Estudiante");
        manager.agregarCliente("German Farias", "Tercera Edad");
        manager.agregarCliente("Fabiola Blanco", "General");
        
        // 4. Simular venta
        System.out.println("\n--- Proceso de Venta de Entradas ---");
        manager.mostrarAsientosDisponibles();
        
        // Venta 1: Estudiante (con descuento)
        manager.venderEntrada(1, "A5", obraDeTeatro);
        
        //Venta 2: Tercera Edad (con descuento)
        manager.venderEntrada(2, "A6", obraDeTeatro);
        
        // Venta 3: Cliente General (sin descuento)
        manager.venderEntrada(3, "A10", obraDeTeatro);
        
        //Prueba de integridad de datos: intentar vender un asiento ya ocupado
        System.out.println("\n--- Intentando vender un asiento ocupado (Prueba de validacion) ---");
        manager.venderEntrada(1, "A6", obraDeTeatro);
        
        // Prueba de referencia cruzada: intentar vender a un cliente que no existe
        System.out.println("\n--- Intentando vender a un cliente inexistente (Prueba de validacion) ---");
        manager.venderEntrada(99, "A11", obraDeTeatro);
        
        // 5. Mostramos el estado final del sistema
        manager.mostrarAsientosDisponibles();
        manager.mostrarVentasDelEvento(obraDeTeatro);
        
        // 6. Prueba de eliminacion de un cliente
        System.out.println("\n--- Eliminando un cliente ---");
        manager.eliminarCliente(3); // Eliminamos a Fabiola Blanco
        
        // Verificamos que ya no podemos venderle a una entrada
        System.out.println("\n--- Intentando vender a cliente eliminado ---");
        manager.venderEntrada(3, "A12", obraDeTeatro);
        
        System.out.println("\n### SISTEMA FINALIZADO ###");
    }
    
}
