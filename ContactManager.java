import java.util.ArrayList;
import java.util.List;

public class ContactManager {
    private final List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("System: Contact added successfully.");
    }

    public void displayAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("System: The contact list is currently empty.");
        } else {
            System.out.println("\n--- CURRENT CONTACT LIST ---");
            for (Contact c : contacts) {
                System.out.println(c);
            }
        }
    }

    public void searchByLastName(String lastName) {
        boolean found = false;
        for (Contact c : contacts) {
            if (c.getLastName().equalsIgnoreCase(lastName)) {
                System.out.println("Search Result: " + c);
                found = true;
            }
        }
        if (!found) System.out.println("System: No contact found with last name: " + lastName);
    }

    public void deleteContact(String lastName) {
        boolean removed = contacts.removeIf(c -> c.getLastName().equalsIgnoreCase(lastName));
        if (removed) {
            System.out.println("System: Contact deleted.");
        } else {
            System.out.println("System: Contact not found. Delete operation failed.");
        }
    }
}
