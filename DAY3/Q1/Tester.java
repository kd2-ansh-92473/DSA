package Q1;

public class Tester {

	public static void main(String[] args) {
		
		Stack st = new Stack();
        System.out.println("STACK TEST");
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println("Pop: " + st.pop());
        System.out.println("Peek: " + st.peek());
		
        Queue q = new Queue();
        System.out.println("\nQUEUE TEST");
        q.enqueue(100);
        q.enqueue(200);
        q.enqueue(300);
        System.out.println("Dequeue: " + q.dequeue());
        System.out.println("Dequeue: " + q.dequeue());

	}

}
