package baekjoon;

import java.util.Scanner;


public class p2738 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int N = scanner.nextInt();
		int M = scanner.nextInt();
		
		int[][] A = makeArray(N, M, scanner);
		int[][] B = makeArray(N, M, scanner);
		int[][] result = hap(N, M, A, B, scanner);
		
		for (int i = 0; i < N ; i++) {
			for (int j = 0; j < M; j++) {
				System.out.print(result[i][j] + " ");
			}
			System.out.println();
		}

		
	}
	
	public static int[][] makeArray(int N, int M, Scanner scanner) {
		int[][] temp = new int[N][M];
		for (int i = 0; i < N ; i++) {
			for (int j = 0; j < M; j++) {
				temp[i][j] = scanner.nextInt();
			}
		}
		return temp;
	}

	public static int[][] hap(int N, int M, int[][] A, int[][] B, Scanner scanner) {
		int[][] temp = new int[N][M];
		for (int i = 0; i < N ; i++) {
			for (int j = 0; j < M; j++) {
				temp[i][j] = A[i][j] + B[i][j];
			}
		}
		return temp;
	}
}
