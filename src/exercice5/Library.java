package exercice5;

import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private Map<Book, Integer> stock = new HashMap<>();
    private Map<User, Set<Book>> loans = new HashMap<>();

    /** Ajoute un livre en stock */
    public void addBook(Book b, int quantity) {
        if (!books.contains(b)) {
            books.add(b);
            stock.put(b, quantity);
        } else {
            stock.put(b, stock.get(b) + quantity);
        }
    }

    /** Prête un livre à un usager si disponible */
    public boolean lendBook(User u, Book b) {
        Integer qty = stock.getOrDefault(b, 0);
        if (qty <= 0) return false;

        stock.put(b, qty - 1);

        loans.computeIfAbsent(u, k -> new HashSet<>());
        Set<Book> userLoans = loans.get(u);

        return userLoans.add(b);
    }

    /** Retourne un livre */
    public boolean returnBook(User u, Book b) {
        Set<Book> userLoans = loans.get(u);
        if (userLoans != null && userLoans.remove(b)) {
            stock.put(b, stock.getOrDefault(b, 0) + 1);
            return true;
        }
        return false;
    }

    /** Liste les livres actuellement disponibles */
    public List<Book> listAvailable() {
        List<Book> available = new ArrayList<>();
        for (Book b : books) {
            if (stock.getOrDefault(b, 0) > 0) {
                available.add(b);
            }
        }
        return available;
    }

    /** Liste les emprunts d’un usager */
    public Set<Book> listLoans(User u) {
        return loans.getOrDefault(u, Collections.emptySet());
    }
    
    /** Recherche par auteur */
    public List<Book> searchByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .toList();
    }

    /** Recherche par titre (mot-clé partiel) */
    public List<Book> searchByTitle(String keyword) {
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}