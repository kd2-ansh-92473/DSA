package Q2;

public class Tester {

	public static void main(String[] args) {
		PostfixEval post = new PostfixEval();
        PrefixEval pre = new PrefixEval();

        String postfix = "10 20 + 5 *";    
        String prefix  = "* + 10 20 5";    

        System.out.println("Postfix Result: " + post.evalPostfix(postfix));
        System.out.println("Prefix Result : " + pre.evalPrefix(prefix));

	}

}
