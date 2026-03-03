package introduction;

public class javapractise3 {

	public static void main(String[] args) {

		// Logic to Print Prime Numbers from 1 to 100

		for (int num = 1; num <= 100; num++) {
			boolean isPrime = true;

			// prime numbers are greater than 1
			if (num <= 1) {
				isPrime = false;

			} else {

				for (int i = 2; i < num; i++) {
					if (num % i == 0) {
						isPrime = false;
						break;
					}

				}
			}

			// print if prime
			if (isPrime) {
				
				System.out.print(num + " ");
			}

		}
		
//		class FibonacciLoop {
//
//		    public static void main(String[] args) {
//
//		        int n = 10;
//		        int a = 0, b = 1;
//
//		        for (int i = 0; i < n; i++) {
//		            System.out.print(a + " ");
//		            int sum = a + b;
//		            a = b;
//		            b = sum;
//		        }
//		    }
//		}

	}

}
