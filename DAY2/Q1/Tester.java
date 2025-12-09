package Q1;

public class Tester {

	public static void main(String[] args) {
		LinkedList l = new LinkedList();
		
		l.addFirst(30);
		l.addFirst(20);
		l.addFirst(10);
		l.addLast(40);
		l.addPosition(25, 2);
		//l.deleteFirst();
		//l.deleteLast();
		l.deletePosition(6);
		l.display();
				
				
	}

}
