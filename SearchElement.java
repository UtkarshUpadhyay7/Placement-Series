package arraytraversal;

import java.util.Scanner;

public class SearchElement {

	public static void main(String[] args) {
		
		//1] create a scanner class
		Scanner sc = new Scanner(System.in);
		
		
		//2] User entered the number for search
		System.out.println("Enter the number");
		int num = sc.nextInt();
		
		
		//3] Initialize the array
		int [] arr = { 4 ,5 , 7 ,8 , 9};
		
		
		//4] traverse the array
		boolean isfound = false;
		int index = -1;
		
		for( int i = 0 ; i < arr.length ;  i++) {
			if( num == arr[i]) {
				isfound = true;
				index = i;
				break;	
			}	
		}
		
		if(isfound) {
			System.out.println("The elements is present at " + index + " index");
		}
		else {
			System.out.println("Elements not found");
		}
		
		
		
		sc.close();
		

	}

}
