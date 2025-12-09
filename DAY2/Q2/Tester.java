package Q2;

import java.util.Scanner;

public class Tester {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeList list = new EmployeeList();
        int choice;

        do {
            System.out.println("\n----- EMPLOYEE MENU -----");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by Name");
            System.out.println("4. Delete Employee by ID");
            System.out.println("5. Update Salary");
            System.out.println("6. Sort Employees by Salary");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.print("Enter empid: ");
                int id = sc.nextInt();
                System.out.print("Enter name: ");
                String name = sc.next();
                System.out.print("Enter salary: ");
                double sal = sc.nextDouble();
                list.addEmployee(id, name, sal);
                break;

            case 2:
                list.display();
                break;

            case 3:
                System.out.print("Enter name to search: ");
                String key = sc.next();
                list.searchByName(key);
                break;

            case 4:
                System.out.print("Enter empid to delete: ");
                int delId = sc.nextInt();
                list.deleteById(delId);
                break;

            case 5:
                System.out.print("Enter empid to update salary: ");
                int upId = sc.nextInt();
                System.out.print("Enter new salary: ");
                double newSal = sc.nextDouble();
                list.updateSalary(upId, newSal);
                break;

            case 6:
                list.sortBySalary();
                break;

            case 7:
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
