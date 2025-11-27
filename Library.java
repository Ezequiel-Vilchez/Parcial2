public class Library {
    private LinkedList books;
    private Stack loanHistory; // TAREA 2: Historial para deshacer préstamos
    
    public Library() {
        this.books = new LinkedList();
        this.loanHistory = new Stack();
    }
    
    public void addBook(Book book) {
        books.add(book);
    }
    
    // --- Búsquedas ---
    
    public Book findBookByIsbn(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            Book b = (Book) books.get(i); 
            if (b.getIsbn().equals(isbn)) {
                return b;
            }
        }
        return null;
    }
    
    public LinkedList findBooksByTitle(String partialTitle) {
        LinkedList results = new LinkedList();
        for (int i = 0; i < books.size(); i++) {
            Book b = (Book) books.get(i);
            if (b.getTitle().toLowerCase().contains(partialTitle.toLowerCase())) {
                results.add(b);
            }
        }
        return results;
    }
    
    // --- Gestión de Préstamos (Tarea 2) ---
    
    public boolean lendBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book != null && book.isAvailable()) {
            book.lend();
            loanHistory.push(book); 
            System.out.println("✅ Préstamo registrado: " + book.getTitle());
            return true;
        }
        System.out.println("❌ No se pudo prestar (No existe o ya prestado): " + isbn);
        return false;
    }
    
    public void undoLastLoan() {
        if (loanHistory.isEmpty()) {
            System.out.println("⚠️ No hay préstamos recientes para deshacer.");
            return;
        }
        
        Book lastBook = (Book) loanHistory.pop(); 
        lastBook.returnBook(); 
        System.out.println("↩️ Préstamo deshecho para: " + lastBook.getTitle());
    }
    
    
    
    public void showAllBooks() {
        System.out.println("\n📚 Catálogo Completo:");
        for (int i = 0; i < books.size(); i++) {
            System.out.println(books.get(i).toString());
        }
    }
}
