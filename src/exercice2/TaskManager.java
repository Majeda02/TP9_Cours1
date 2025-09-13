package exercice2;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();

    /** Ajoute une tâche à la liste */
    public void addTask(String description, int priority, LocalDate dueDate) {
        tasks.add(new Task(description, priority, dueDate));
    }

    /** Supprime la tâche d’ID donné, retourne true si trouvée */
    public boolean removeTask(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }

    /** Met à jour le statut d’une tâche, retourne true si trouvée */
    public boolean updateStatus(int id, Status newStatus) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }

    /** Renvoie une nouvelle liste de toutes les tâches */
    public List<Task> listTasks() {
        return new ArrayList<>(tasks);
    }

    /** Filtre les tâches par statut */
    public List<Task> filterByStatus(Status status) {
        return tasks.stream()
                     .filter(t -> t.getStatus() == status)
                     .collect(Collectors.toList());
    }

    /** Filtre les tâches par priorité */
    public List<Task> filterByPriority(int priority) {
        return tasks.stream()
                     .filter(t -> t.getPriority() == priority)
                     .collect(Collectors.toList());
    }

    /** Trie en place par priorité croissante */
    public void sortByPriority() {
        tasks.sort(Comparator.comparingInt(Task::getPriority));
    }
    /** Trier en place par date  */
    public void sortByDueDate() {
        tasks.sort(Comparator.comparing(Task::getDueDate));
    }
    
    /** Sauvegarder dans un fichier texte */
    public void saveToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Task t : tasks) {
                pw.printf("%d;%s;%d;%s;%s%n",
                        t.getId(),
                        t.getDescription(),
                        t.getPriority(),
                        t.getStatus(),
                        t.getDueDate());
            }
            System.out.println("Tâches sauvegardées dans " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
