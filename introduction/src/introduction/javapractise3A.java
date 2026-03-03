package introduction;

public class javapractise3A {

	public static void main(String[] args) {

		// Outer loop: Check every number from 2 to 100
		for (int num = 2; num <= 100; num++) 
	//	 int num = 7;
		
		{
			// Step 1: Assume current number is prime
			boolean isPrime = true;
			/*
			 * Step 2: Check divisibility We only check from 2 to square root of the number.
			 * Math.sqrt(num) returns the square root of the number. This improves
			 * performance.
			 */

			for (int i = 2; i <= Math.sqrt(num); i++) {

				// If number is divisible by i, it is not prime

				if (num % i == 0) {
					isPrime = false;
					break;
				}
			}
			// Step 3: If number is still prime, print it
			if (isPrime) {
				System.out.print(num + " ");
			}
		}
	}

}
