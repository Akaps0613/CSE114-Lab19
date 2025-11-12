package Lab19;

import java.util.Arrays;

public class Part1 {
	public static void sort(int[][] m) {
		for (int i = 0; i < m.length - 1; i++) {
			for (int j = i + 1; j < m.length; j++) {
				if (m[i][0] > m[j][0] || (m[i][0] == m[j][0] && m[i][1] > m[j][1])) {
					// swap entire rows
					int[] temp = m[i];
					m[i] = m[j];
					m[j] = temp;
				}
			}
		}
	}

	public static void main(String[] args) {
		int[][] m = { { 4, 2 }, { 1, 7 }, { 4, 5 }, { 1, 2 }, { 1, 1 }, { 4, 1 } };

		System.out.println("Before sorting:");
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.print(m[i][j] + " ");
			}
			System.out.println();
		}

		sort(m);

		System.out.println("\nAfter sorting:");
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.print(m[i][j] + " ");
			}
			System.out.println();
		}
	}

}
