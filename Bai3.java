package baitapbuoi6;

import java.util.Scanner;

public class Bai3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n;
		do {
			System.out.println("Nhập số n > 0");
			n = scanner.nextInt();
			if(n<=0) System.out.println("n không hợp lệ. Vui lòng nhập lại");
		} while(n<=0);
		int sum=0;
		for(int i=1; i<n; i +=2)
			sum += i;
		System.out.println("Tổng các số nguyên dương lẻ nhỏ hơn n là: " + sum);
	}
}

