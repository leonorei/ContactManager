import java.util.*;

public class ContactManager {
    private ArrayList<Contact> contacts;

    public ContactManager() {
        contacts = new ArrayList<>();
    }

    // Add a contact
    public void addContact(Contact c) {
        contacts.add(c);
    }

    // Display all contacts
    public void displayContacts() {
        for (Contact c : contacts) {
            System.out.println(c);
        }
    }

    // Linear Search by Name
    public void linearSearch(String name) {
        boolean found = false;
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                System.out.println("Found: " + c);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Contact not found!");
        }
    }

    // Bubble Sort by Name
    public void bubbleSort() {
        int n = contacts.size();
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (contacts.get(j).getName().compareToIgnoreCase(contacts.get(j+1).getName()) > 0) {
                    // swap
                    Contact temp = contacts.get(j);
                    contacts.set(j, contacts.get(j+1));
                    contacts.set(j+1, temp);
                }
            }
        }
    }

    // Merge Sort by Name
    public void mergeSort() {
        contacts = mergeSortRecursive(contacts);
    }

    private ArrayList<Contact> mergeSortRecursive(ArrayList<Contact> list) {
        if (list.size() <= 1) return list;

        int mid = list.size() / 2;
        ArrayList<Contact> left = new ArrayList<>(list.subList(0, mid));
        ArrayList<Contact> right = new ArrayList<>(list.subList(mid, list.size()));

        left = mergeSortRecursive(left);
        right = mergeSortRecursive(right);

        return merge(left, right);
    }

    private ArrayList<Contact> merge(ArrayList<Contact> left, ArrayList<Contact> right) {
        ArrayList<Contact> merged = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getName().compareToIgnoreCase(right.get(j).getName()) <= 0) {
                merged.add(left.get(i++));
            } else {
                merged.add(right.get(j++));
            }
        }

        while (i < left.size()) merged.add(left.get(i++));
        while (j < right.size()) merged.add(right.get(j++));
        return merged;
    }

    // Binary Search by Name (Array must be sorted)
    public void binarySearch(String name) {
        int left = 0, right = contacts.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = contacts.get(mid).getName().compareToIgnoreCase(name);
            if (cmp == 0) {
                System.out.println("Found: " + contacts.get(mid));
                return;
            } else if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println("Contact not found!");
    }
}