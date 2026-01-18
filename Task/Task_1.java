package Task;

	import java.util.Scanner;

	public class Task_1 {


		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			//Declare 2D Array
			int[][] arr = new int[2][2];
			
			// initialize
			for(int r = 0 ; r < 2 ; r++) {
				for(int c=0; c<2 ;c++) {
					arr[r][c] = sc.nextInt();
				}
			}
			int evenCount = 0;
			int oddCount = 0;
			
			//Logic
			for(int r = 0 ; r < 2 ; r++) {
				for(int c=0; c<2 ;c++) {
					if(arr[r][c] % 2 == 0) {
						evenCount++;
					}
					else {
						oddCount++;
					}
				}
			}
			//Display
			System.out.println("Even Count : "+ evenCount);
			System.out.println("odd Count : "+oddCount);
			sc.close();
			
		}

	}


