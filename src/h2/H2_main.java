package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i = 8;
		int j = 0;
		int k = 3;
		int min;
		int max;
		if (i < j && i < k) {
			min = i;
		} else if (j < k) {
			min = j;
		} else {
			min = k;
		}

		if (i > j && i > k) {
			max = i;
		} else if (j > k) {
			max = j;
		} else {
			max = k;
		}

		System.out.println("min = " + min);
		System.out.println("max = " + max);
	}
}
