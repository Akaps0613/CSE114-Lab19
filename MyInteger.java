package Lab19;

public class MyInteger {
	private int value;

	public MyInteger(int value) {
		this.value = value;
	}

	public int getValue() {
		return value;
	}

	public boolean isEven() {
		if (value % 2 == 0) {
			return true;
		}
		return false;
	}

	public boolean isOdd() {
		if (value % 2 != 0) {
			return true;
		}
		return false;
	}

	public boolean isPrime() {
		for (int i = 2; i < Math.sqrt(value); i++) {
			if (value % i == 0)
				return false;
		}
		return true;
	}

	// Static methods
	public static boolean isEven(MyInteger myInt) {
		return myInt.isEven();
	}

	public static boolean isOdd(MyInteger myInt) {
		return myInt.isOdd();
	}

	public static boolean isPrime(MyInteger myInt) {
		return myInt.isPrime();
	}

	// Equals methods
	public boolean equals(int number) {
		return this.value == number;
	}

	public boolean equals(MyInteger myInt) {
		return this.value == myInt.value;
	}

	public static void main(String[] args) {
		MyInteger n1 = new MyInteger(7);
		MyInteger n2 = new MyInteger(8);

		System.out.println("n1 = " + n1.getValue());
		System.out.println("n2 = " + n2.getValue());

		System.out.println("\nInstance Methods:");
		System.out.println("n1 is even? " + n1.isEven());
		System.out.println("n1 is odd? " + n1.isOdd());
		System.out.println("n1 is prime? " + n1.isPrime());
		System.out.println("n2 is even? " + n2.isEven());
		System.out.println("n2 is prime? " + n2.isPrime());

		System.out.println("\nStatic Methods:");
		System.out.println("MyInteger.isEven(n1)? " + MyInteger.isEven(n1));
		System.out.println("MyInteger.isPrime(n2)? " + MyInteger.isPrime(n2));

		System.out.println("\nEquality Tests:");
		System.out.println("n1 equals 7? " + n1.equals(7));
		System.out.println("n1 equals n2? " + n1.equals(n2));
		System.out.println("n2 equals 8? " + n2.equals(8));
	}

}
