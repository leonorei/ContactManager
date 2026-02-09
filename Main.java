import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactManager manager = new ContactManager();
        Scanner sc = new Scanner(System.in);

        // Adding some contacts (You can let user input them too)
        manager.addContact(new Contact("Alice", "1234567890", "alice@mail.com"));
        manager.addContact(new Contact("Bob", "0987654321", "bob@mail.com"));
        manager.addContact(new Contact("Charlie", "1112223333", "charlie@mail.com"));

        System.out.println("All Contacts:");
        manager.displayContacts();

        System.out.println("\nLinear Search for 'Bob':");
        manager.linearSearch("Bob");

        System.out.println("\nBubble Sort Contacts:");
        manager.bubbleSort();
        manager.displayContacts();

        System.out.println("\nMerge Sort Contacts:");
        manager.mergeSort();
        manager.displayContacts();

        System.out.println("\nBinary Search for 'Charlie':");
        manager.binarySearch("Charlie");
    }
}