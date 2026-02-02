package baitapbuoi6;

import java.util.Random;
import java.util.Scanner;

public class Bai1 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int play;
		int diemCuaMay = 0;
		int diemCuaNguoi = 0;
		do {
			Random generator = new Random ();
			int luaChonCuaMay = generator.nextInt(3) + 1;
			System.out.println("Nhập lựa chọn của bạn (1: Búa; 2: Bao; 3: Kéo)");
			int luaChonCuaNguoi = scanner.nextInt();
			while (luaChonCuaNguoi < 1 || luaChonCuaNguoi > 3) {
				System.out.println("Nhập không hợp lệ. Vui lòng nhập lại");
				luaChonCuaNguoi = scanner.nextInt();
			}
				
			if(luaChonCuaMay == luaChonCuaNguoi) {
				if(luaChonCuaMay == 1) System.out.println("Người và Máy đều chọn Búa");
				else if(luaChonCuaMay == 2) System.out.println("Người và Máy đều chọn Bao");
				else if(luaChonCuaMay == 3) System.out.println("Người và Máy đều chọn Kéo");
				System.out.println("Kết quả: Hòa");
			}
			else {
				if(luaChonCuaMay == 1) {
					System.out.println("Máy chọn Búa");
					if(luaChonCuaNguoi == 2) {
						System.out.println("Người chọn Bao");
						System.out.println("Kết quả: Người thắng");
						diemCuaNguoi++;
					}
					else if(luaChonCuaNguoi == 3) {
						System.out.println("Người chọn Kéo");
						System.out.println("Kết quả: Máy thắng");
						diemCuaMay++;
					}
				}
				else if(luaChonCuaMay == 2) {
					System.out.println("Máy chọn Bao");
					if(luaChonCuaNguoi == 3) {
						System.out.println("Người chọn Kéo");
						System.out.println("Kết quả: Người thắng");
						diemCuaNguoi++;
					}
					else if(luaChonCuaNguoi == 1) {
						System.out.println("Người chọn Búa");
						System.out.println("Kết quả: Máy thắng");
						diemCuaMay++;
					}
				}
				else if(luaChonCuaMay == 3) {
					System.out.println("Máy chọn Kéo");
					if(luaChonCuaNguoi == 1) {
						System.out.println("Người chọn Búa");
						System.out.println("Kết quả: Người thắng");
						diemCuaNguoi++;
					}
					else if(luaChonCuaNguoi == 2) {
						System.out.println("Người chọn Bao");
						System.out.println("Kết quả: Máy thắng");
						diemCuaMay++;
					}
				}
			}
			
			System.out.println("Bạn muốn chơi tiếp không? (Số bất kỳ: Có; Số 0: Dừng)");
			play = scanner.nextInt();
		} while (play != 0);
		if(diemCuaMay == diemCuaNguoi) {
			System.out.println("Người và Máy thắng bằng nhau");
		}
		else if(diemCuaMay > diemCuaNguoi) {
			System.out.println("Máy thắng nhiều hơn");
		}
		else {
			System.out.println("Người thắng nhiều hơn");
		}
		System.out.println("Tỉ số giữa Người - Máy là: " + diemCuaNguoi + " - " + diemCuaMay);
	}
}
