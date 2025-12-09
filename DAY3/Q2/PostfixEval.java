package Q2;

import java.util.*;

class PostfixEval {
    public int evalPostfix(String exp) {
        Stack<Integer> st = new Stack<>();
        String[] tokens = exp.split(" ");

        for (String t : tokens) {
            if (t.matches("\\d+")) {
                st.push(Integer.parseInt(t));
            } else {
                int b = st.pop();
                int a = st.pop();
                switch (t) {
                    case "+": st.push(a + b); break;
                    case "-": st.push(a - b); break;
                    case "*": st.push(a * b); break;
                    case "/": st.push(a / b); break;
                }
            }
        }
        return st.pop();
    }
}