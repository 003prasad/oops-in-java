import java.util.ArrayList;
import java.util.Scanner;

public class intro {
    String name;
    int roll;

    public void display() {
        System.out.print("Student Roll: " + roll);
        System.out.print("\tStudent Name: " + name);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        ArrayList<intro> students = new ArrayList<>();
        int choice;

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1) Add Data");
            System.out.println("2) Display");
            System.out.println("3) Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    intro std = new intro();
                    System.out.print("Enter Student Name: ");
                    std.name = sc.nextLine();
                    System.out.print("Enter Student Roll: ");
                    std.roll = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    students.add(std);
                    System.out.println("Student added successfully!");
                    break;
                case 2:
                    System.out.println("\nAll Students Data:");
                    for (intro s : students) {
                        s.display();
                        System.out.println();
                    }
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
