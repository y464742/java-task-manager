import java.util.ArrayList;
import java.util.List;

/**
 * Task Manager - a small Java practice project by Yasir Ali.
 * Run: javac Main.java && java Main
 */
public class Main {
    static class Task {
        String title;
        boolean done;

        Task(String title) {
            this.title = title;
            this.done = false;
        }

        public String toString() {
            return (done ? "[x] " : "[ ] ") + title;
        }
    }

    public static void main(String[] args) {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Check email"));
        tasks.add(new Task("Update CV"));
        tasks.add(new Task("Practice Flutter"));

        tasks.get(0).done = true;

        System.out.println("My Tasks");
        System.out.println("-".repeat(30));
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }

        long done = tasks.stream().filter(t -> t.done).count();
        System.out.println("\nDone: " + done + " / " + tasks.size());
    }
}
