package Task;

	import java.util.Scanner;
	public class Task_3 {
			public static void main(String[] args) {
				Scanner sc = new Scanner(System.in);
				
				//declare 2D array
				int[][] arr = new int[3][3];
				
				//initialize
				for(int r = 0; r < 3; r++) {
					for(int c = 0; c < 3; c++) {
						arr[r][c] = sc.nextInt();
					}
				}
				  boolean isIdentity = true;

			        // Check identity matrix condition
			        for (int r = 0; r < 3; r++) {
			            for (int c = 0; c < 3; c++) {
			                if (r == c && arr[r][c] != 1) {
			                    isIdentity = false;
			                    break;
			                } else if (r != c && arr[r][c] != 0) {
			                    isIdentity = false;
			                    break;
			                }
			            }
			        }

			        // Output result
			        if (isIdentity) {
			            System.out.println("YES");
			        } else {
			            System.out.println("NO");
			        }
				
				sc.close();
				
			}

		}

