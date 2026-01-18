package Task;
	import java.util.Scanner;

	public class Task_4 {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			//declare 2D array
			int[][] a = new int[2][2];
			int[][] b = new int[2][2];
			int[][] result = new int[2][2];
			
			//first matrix
			for(int r = 0; r < 2; r++) 
				for(int c = 0; c < 2; c++) 
					a[r][c] = sc.nextInt();
				
				// second matrix
				for(int r = 0; r < 2; r++) 
					for(int c = 0; c < 2; c++) 
						b[r][c] = sc.nextInt();
					
				//Multiply two matrices
				for(int r = 0; r < 2; r++) 
					for(int c = 0; c < 2; c++) 
						for(int k=0; k< 2;k++)
						result[r][c] += a[r][k] * b[k][c];
				
				//output
			for(int r = 0; r < 2; r++) {
				for(int c = 0; c < 2; c++) {
					System.out.print(result[r][c] + " ");
				}
				System.out.println();
				
			}
			sc.close();

		}

	}


