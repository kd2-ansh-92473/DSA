package Q2;
import java.util.*;

class PrefixEval {
    public int evalPrefix(String exp) {
        Stack<Integer> st = new Stack<>();
        String[] tokens = exp.split(" ");

        for (int i = tokens.length - 1; i >= 0; i--) {
            String t = tokens[i];

            if (t.matches("\\d+")) {
                st.push(Integer.parseInt(t));
            } else {
                int a = st.pop();
                int b = st.pop();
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

