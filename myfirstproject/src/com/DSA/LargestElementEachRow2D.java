package com.DSA;

public class LargestElementEachRow2D {

	public static void main(String[] args) {
		int[][] a = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };

		for (int i = 0; i < a.length; i++) {
			int Largest = a[i][0];
			for (int j = 0; j < a[i].length; j++) {
				if (a[i][j] > Largest) {
					Largest = a[i][j];
				}
				
			}
			System.out.println(Largest);

		}

	}
}
