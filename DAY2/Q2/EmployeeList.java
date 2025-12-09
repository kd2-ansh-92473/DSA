package Q2;




public class EmployeeList {

	//this will work as node
	static class EmployeeNode {
	    int empid;
	    String name;
	    double salary;
	    EmployeeNode next;

	    EmployeeNode(int id, String name, double sal) {
	        this.empid = id;
	        this.name = name;
	        this.salary = sal;
	        this.next = null;
	    }
	}
	
	private EmployeeNode head;
	
	public EmployeeList() {
		head=null;
	}
	
	public void addEmployee(int id, String name, double sal) {
		EmployeeNode newnode = new EmployeeNode(id,name,sal);
		if(head == null)
			head = newnode;
		else {
			EmployeeNode trav = head;
			while(trav.next != null)
				trav = trav.next;
			trav.next = newnode;
		}
	}
		
	public void display() {
		if(head==null) {
			System.out.println("No Employees Yet");
			return;
		}
		EmployeeNode trav = head;
		System.out.println("Employee List : ");
		while(trav != null) {
			System.out.println("ID: " + trav.empid);
			System.out.println("Name: " + trav.name);
			System.out.println("Salary: " + trav.salary);
			trav = trav.next;
		}
		System.out.println("");
	}
	
	public void searchByName(String Name) {
		if(head==null) {
			System.out.println("No Employees in List");
			return;
		}
		EmployeeNode trav = head;
		
		while(trav != null) {
			if(trav.name.equals(Name)) {
				System.out.println("Employee : ");
				System.out.println("ID: " + trav.empid);
				System.out.println("Name: " + trav.name);
				System.out.println("Salary: " + trav.salary);
				return;
			}
			trav = trav.next;
		}
		System.out.println("Not Found");
		System.out.println("");
	}
	
	public void deleteById(int id) {
        if (head == null)
            return;

        if (head.empid == id) {
            head = head.next;
            return;
        }

        EmployeeNode trav = head;
        while (trav.next != null && trav.next.empid != id)
            trav = trav.next;

        if (trav.next == null) {
            System.out.println("Employee not found.");
        } else {
            trav.next = trav.next.next;
            System.out.println("Employee deleted.");
        }
    }
	
	
	public void updateSalary(int id, double newSalary) {
        EmployeeNode trav = head;
        while (trav != null) {
            if (trav.empid == id) {
                trav.salary = newSalary;
                System.out.println("Salary updated.");
                return;
            }
            trav = trav.next;
        }
        System.out.println("Employee not found.");
    }
	
	public void sortBySalary() {
        if (head == null || head.next == null)
            return;

        EmployeeNode i, j;
        for (i = head; i != null; i = i.next) {
            for (j = i.next; j != null; j = j.next) {
                if (i.salary > j.salary) {
                    // swap only data
                    double tempSal = i.salary;
                    i.salary = j.salary;
                    j.salary = tempSal;

                    String tempName = i.name;
                    i.name = j.name;
                    j.name = tempName;

                    int tempId = i.empid;
                    i.empid = j.empid;
                    j.empid = tempId;
                }
            }
        }
        
        System.out.println("Employees sorted by salary.");
        display();
	
	}
}
