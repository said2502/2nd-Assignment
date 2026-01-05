import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Staff> staffList = new ArrayList<>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n--- Staff Management Menu ---");
            System.out.println("1. Add Chef");
            System.out.println("2. Add Manager");
            System.out.println("3. View All Staff");
            System.out.println("4. Show Work (Polymorphism)");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            option = input.nextInt();
            input.nextLine();

            switch (option) {
                case 1 -> addChef(input);
                case 2 -> addManager(input);
                case 3 -> showAll();
                case 4 -> showWork();
                case 0 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid option, try again.");
            }

        } while (option != 0);

        input.close();
    }

    static void addChef(Scanner input) {
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Age: ");
        int age = input.nextInt();
        System.out.print("Salary: ");
        double salary = input.nextDouble();
        input.nextLine();
        System.out.print("Specialty: ");
        String specialty = input.nextLine();

        staffList.add(new Chef(name, age, salary, specialty));
        System.out.println("Chef added successfully!");
    }

    static void addManager(Scanner input) {
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Age: ");
        int age = input.nextInt();
        System.out.print("Salary: ");
        double salary = input.nextDouble();
        System.out.print("Team size: ");
        int teamSize = input.nextInt();
        input.nextLine();

        staffList.add(new Manager(name, age, salary, teamSize));
        System.out.println("Manager added successfully!");
    }

    static void showAll() {
        if (staffList.isEmpty()) {
            System.out.println("No staff added yet.");
        } else {
            for (Staff s : staffList) {
                s.showInfo();
                System.out.println("------------");
            }
        }
    }

    static void showWork() {
        if (staffList.isEmpty()) {
            System.out.println("No staff to show work.");
        } else {
            for (Staff s : staffList) {
                s.work();
                if (s instanceof Chef c) {
                    System.out.println("Specialty: " + c.getSpecialty());
                } else if (s instanceof Manager m) {
                    System.out.println("Team size: " + m.getTeamSize());
                }
                System.out.println("------------");
            }
        }
    }
}