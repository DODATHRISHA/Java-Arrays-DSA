package com.DSA;

public class LastRow {

	public static void main(String[] args) {
		int[][] a = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
		for (int j = 0; j < a.length; j++) {
			System.out.println(a[2][j]);
		}

	}

}
