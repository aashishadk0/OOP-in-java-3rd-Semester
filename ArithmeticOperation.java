class ArithmeticOperation {
	public static int addNumbers(int a, int b) {
		int sum = a + b;
		return sum;
	}

	public static int subNumbers(int a, int b) {
		int diff = a - b;
		return diff;
	}

	public static void main(String[] args) {
		System.out.println(addNumbers(4, 6));
		System.out.println(subNumbers(5, 2));
	}
}