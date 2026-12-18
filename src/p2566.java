package baekjoon;

import java.util.Scanner;

public class p2566 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int max=-1;
		int temp_i=0;
		int temp_j=0;
		
		for (int i=1 ; i<=9 ; i++) {
			for (int j=1 ; j<=9 ; j++) {
				int temp = scanner.nextInt();
				if (temp > max) {
					max = temp;
					temp_i = i;
					temp_j = j;
				}
			}
		}
		
		System.out.println(max);
		System.out.println(temp_i + " " + temp_j);
	}

}
