package baekjoon;
import java.util.Scanner;

public class p2630 {
	int blue;	//(1인 색종이)
	int white;	//(0인 색종이)
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int N =  scanner.nextInt();

		
		int[][] arr = new int[N][N];
		for (int i=0; i<N; i++) {
			for (int j=0; j<N; j++) {
				arr[i][j] = scanner.nextInt();
			}
		}
		
		
		
		
	}
	
	public static int paper(int[][] arr) {
		
		return 0;
	}
	
	public static boolean allblue(int[][] arr) {
		if (arr.length == 1) {
			if (arr[0][0] == 1) return blue;
		}
		
		for (int i=0; i<arr.length; i++) {
			
		}
		return true;
	}

}
