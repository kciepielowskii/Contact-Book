import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactManager manager = new ContactManager();
        Scanner scanner = new Scanner(System.in);
        boolean active = true;

        while (active) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Add New Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search by Last Name");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit System");
            System.out.print("Select command (1-5): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter First Name: "); String fn = scanner.nextLine();
                    System.out.print("Enter Last Name: "); String ln = scanner.nextLine();
                    System.out.print("Enter Phone Number: "); String ph = scanner.nextLine();
                    manager.addContact(new Contact(fn, ln, ph));
                }
                case 2 -> manager.displayAllContacts();
                case 3 -> {
                    System.out.print("Search Last Name: ");
                    manager.searchByLastName(scanner.nextLine());
                }
                case 4 -> {
                    System.out.print("Enter Last Name to delete: ");
                    manager.deleteContact(scanner.nextLine());
                }
                case 5 -> {
                    active = false;
                    System.out.println("System shutting down... Blue skies, Konrad!");
                }
                default -> System.out.println("System Error: Invalid command.");
            }
        }
        scanner.close();
    }
}
