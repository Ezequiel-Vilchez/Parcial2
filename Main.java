public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE BIBLIOTECA ===");
        
        
        Library biblioteca = new Library();
        
        // 1. Crear libros
        Book libro1 = new Book("El Principito", "978-1", "Saint-Exupery", 1943);
        Book libro2 = new Book("Cien Años de Soledad", "978-2", "García Márquez", 1967);
        Book libro3 = new Book("Java a Fondo", "978-3", "Pablo Augusto", 2020);
        
        // 2. Agregar libros al sistema
        biblioteca.addBook(libro1);
        biblioteca.addBook(libro2);
        biblioteca.addBook(libro3);
        
        // Mostramos el catálogo inicial
        biblioteca.showAllBooks();
        
        
        
        System.out.println(" PRUEBA DE PRÉSTAMOS (Tarea 2) ---");
        
        
        biblioteca.lendBook("978-1"); 
        
        
        biblioteca.lendBook("978-3"); 
        
        System.out.println("\nEstado actual:");
        biblioteca.showAllBooks(); // Deberían salir como PRESTADO
        
       
        System.out.println(" El último préstamo fue un error. Deshaciendo...");
        biblioteca.undoLastLoan(); // Debería devolver "Java a Fondo"
        
        System.out.println("Estado después de deshacer:");
        biblioteca.showAllBooks(); // "Java a Fondo" debe estar DISPONIBLE de nuevo
    }
}
