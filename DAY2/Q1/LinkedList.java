package Q1;

public class LinkedList {

	static class Node{
		private int data;
		private Node next;
		public Node(int value) {
			data = value;
			next = null;
		}
	}
	
	private Node tail;
	
	public LinkedList() {
		tail = null;
	}
	
	public boolean isEmpty() {
		return tail == null;
	}
	
	public void display(){
		if(tail == null)
			return;
		Node trav = tail.next;
		System.out.print("List : ");
		do {
			System.out.print(" " + trav.data);
			trav = trav.next;
		}while(trav != tail.next);
		System.out.println("");	
	}
	
	public void addFirst(int value) {
		Node newnode = new Node(value);
	
		if(tail==null) {
			tail = newnode;
			newnode.next= newnode;
		}
		else {
			newnode.next = tail.next;
			tail.next = newnode;
		}
	}
	
	public void addLast(int value) {
		Node newnode = new Node(value);
	
		if(tail==null) {
			tail = newnode;
			newnode.next= newnode;
		}
		else {
			newnode.next= tail.next;
			tail.next=newnode;
			tail=newnode;
		}
	}
	
	public void addPosition(int value, int pos) {
		Node newnode = new Node(value);
	
		if(tail==null) {
			tail = newnode;
			newnode.next= newnode;
			return;
		}
		else {
			Node trav = tail.next;
			for(int i = 0 ; i<pos-1;i++) {
				trav=trav.next;
			}
			newnode.next = trav.next;
			trav.next = newnode;
			if (trav == tail) {
		        tail = newnode;
		    }
			
		}
	}
	
	
	public void deleteFirst() {	
		if(tail==null) {
			return;
		}
		
		else if(tail==tail.next) {
			tail=null;
			return;
		}
		else {
			tail.next=tail.next.next;
			
		}
		
	}
	public void deleteLast() {
		if(tail==null) {
			return;
		}
		
		else if(tail==tail.next) {
			tail=null;
			return;
		}
		else {
			Node trav = tail.next;
			while(trav.next!=tail) {
				trav=trav.next;
			}
			trav.next=tail.next;
			tail=trav;
		}
		
	}
	
	

	public void deletePosition(int pos) {
		if(tail==null) {
			return;
		}
		if (tail==tail.next) {
			tail=null;	
			return;
		}
		if (pos == 1) {
	        tail.next = tail.next.next;   // skip old head
	        return;
	    }
		else {
			Node trav = tail.next; 
			for (int i=1; i<pos-1; i++) {
				trav=trav.next;
				if (trav.next == tail.next) {
		            System.out.println("Invalid position");
		            return;
		        }
			}
			trav.next = trav.next.next;
			if (trav.next == tail) {
		        tail = trav;
		    }
		}
	    
		
	}
	
	public void deleteAll() {
		tail = null;
	}
	
	
	
}
