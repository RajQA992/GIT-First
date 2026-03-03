package introduction;
//Write a java program to print a Fibonacci sequence
public class FibonacciLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	    int n = 10;
        int a = 0, b = 1;

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int sum = a + b;
            a = b;
            b = sum;
        }
		
		
	}

}
