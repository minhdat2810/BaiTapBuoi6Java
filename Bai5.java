package baitapbuoi6;

import java.util.Scanner;

public class Bai5 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập số tiền anh X gửi");
		double x = scanner.nextDouble();
		System.out.println("Nhập số tiền anh X muốn có trong tương lai");
		double y = scanner.nextDouble();
		System.out.println("Nhập % lãi tiết kiệm");
		double t = scanner.nextDouble();
		int count = 0;
		while (x < y) {
			x += x*t/100;
			count++;
		}
		System.out.println("Số năm anh X phải đợi là: " + count);
	}
}
