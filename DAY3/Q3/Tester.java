package Q3;

import java.util.*;

public class Tester {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedListUndo list = new LinkedListUndo();

        Stack<String> undo = new Stack<>();
        Stack<String> redo = new Stack<>();

        int choice, value;

        while (true) {
            System.out.println("\n LINKED LIST ");
            System.out.println("1. Insert at End");
            System.out.println("2. Delete Last");
            System.out.println("3. Display List");
            System.out.println("4. Undo");
            System.out.println("5. Redo");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:
                undo.push(list.snapshot());
                if (undo.size() > 5) undo.remove(0);
                redo.clear();

                System.out.print("Enter value: ");
                value = sc.nextInt();
                list.insertEnd(value);
                break;

            case 2:
                undo.push(list.snapshot());
                if (undo.size() > 5) undo.remove(0);
                redo.clear();

                list.deleteEnd();
                break;

            case 3:
                list.display();
                break;

            case 4: // UNDO
                if (!undo.isEmpty()) {
                    redo.push(list.snapshot());
                    list.load(undo.pop());
                    System.out.println("Undo performed.");
                } else {
                    System.out.println("Nothing to undo!");
                }
                break;

            case 5: // REDO
                if (!redo.isEmpty()) {
                    undo.push(list.snapshot());
                    list.load(redo.pop());
                    System.out.println("Redo performed.");
                } else {
                    System.out.println("Nothing to redo!");
                }
                break;

            case 6:
                System.out.println("Exiting...");
                return;

            default:
                System.out.println("Invalid option!");
            }
        }
    }
}

