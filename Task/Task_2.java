package Task;
	import java.util.Scanner;
	public class Task_2 {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);

			//Declare 2D Array
			int[][] arr = new int[3][3];
			
			//initialize
			for(int r = 0; r < 3; r++) {
				for(int c = 0; c < 3; c++) {
					arr[r][c] = sc.nextInt();
				}
			}
			//Logic
			for(int r = 0 ; r < 3 ; r++) {
				int max = arr[r][0]; //first ellement is maximum
				for(int c=0; c < 3 ;c++) {
					if(arr[r][c] > max ) {
					max = arr[r][c];
				}
			}
			//Display
			System.out.print(max + "  ");
		}
			sc.close();
			
		}

	}


