import java.util.ArrayList;
import java.util.Scanner;

class Task {
    String name;
    String dueDate;

    Task(String name, String dueDate) {
        this.name = name;
        this.dueDate = dueDate;
    }
}

public class tugasimk1 {

    static ArrayList<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\nCommand:");
            System.out.println("1. add-task");
            System.out.println("2. list-task");
            System.out.println("3. exit");

            System.out.print("Masukkan perintah: ");
            String command = input.nextLine();

            if (command.equals("add-task")) {
                System.out.print("Nama tugas: ");
                String name = input.nextLine();

                System.out.print("Tanggal deadline: ");
                String due = input.nextLine();

                tasks.add(new Task(name, due));
                System.out.println("Task berhasil ditambahkan!");

            } else if (command.equals("list-task")) {

                System.out.println("\nDaftar Tugas:");
                for (Task t : tasks) {
                    System.out.println("- " + t.name + " | Due: " + t.dueDate);
                }

            } else if (command.equals("exit")) {
                break;
            } else {
                System.out.println("Perintah tidak dikenal.");
            }
        }

        input.close();
    }
}