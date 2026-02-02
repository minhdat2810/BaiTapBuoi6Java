package baitapbuoi6;

import java.util.Scanner;

public class Bai4 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập n");
		int n = scanner.nextInt();
		System.out.println("Nhập x");
		int x = scanner.nextInt();
		int sum = 0;
		for(int i = 1; i <= n; i++) {
			sum += Math.pow(x, i);
		}
		System.out.println("Kết quả S(n) là: " + sum);
	}
}
