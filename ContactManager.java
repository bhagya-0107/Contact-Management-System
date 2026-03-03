
import java.util.*;
import java.util.regex.Pattern;

public class ContactManager {

    private static ArrayList<Contact> contacts = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n *** Contact Management ***");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");

            System.out.print("Choose Option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 ->
                    addContact();
                case 2 ->
                    viewContacts();
                case 3 ->
                    searchContact();
                case 4 ->
                    updateContact();
                case 5 ->
                    deleteContact();
                case 6 ->
                    System.exit(0);
                default ->
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private static void addContact() {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        // Phone validation
        if (!phone.matches("\\d+")) {
            System.out.println("Phone must contain only digits!");
            return;
        }

        // Duplicate phone check
        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {
                System.out.println("Contact with this phone already exists!");
                return;
            }
        }

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        if (!Pattern.matches(EMAIL_REGEX, email)) {
            System.out.println("Invalid Email Format!");
            return;
        }

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact Added Successfully!");
    }

    private static void viewContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        for (Contact c : contacts) {
            System.out.println("-------------------");
            System.out.println(c);
        }
    }

    private static void searchContact() {

        System.out.print("Enter name to search: ");
        String search = sc.nextLine().toLowerCase();

        boolean found = false;

        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(search)) {
                System.out.println("-------------------");
                System.out.println(c);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No contact found.");
        }
    }

    private static void updateContact() {

        System.out.print("Enter phone number to update: ");
        String phone = sc.nextLine();

        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {

                System.out.print("New Name: ");
                c.setName(sc.nextLine());

                System.out.print("New Email: ");
                String email = sc.nextLine();

                if (!Pattern.matches(EMAIL_REGEX, email)) {
                    System.out.println("Invalid Email!");
                    return;
                }

                c.setEmail(email);

                System.out.println("Contact Updated!");
                return;
            }
        }

        System.out.println("Contact not found.");
    }

    private static void deleteContact() {

        System.out.print("Enter phone number to delete: ");
        String phone = sc.nextLine();

        Iterator<Contact> iterator = contacts.iterator();

        while (iterator.hasNext()) {
            Contact c = iterator.next();

            if (c.getPhone().equals(phone)) {
                iterator.remove();
                System.out.println("Contact Deleted!");
                return;
            }
        }

        System.out.println("Contact not found.");
    }
}
