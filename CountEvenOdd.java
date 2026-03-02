package arraytraversal;

public class CountEvenOdd {
	public static void main(String[] args) {
		
		//1] Initialize the array
		int array [] = { 3 , 2 , 4 , 15 , 10 } ;
		int even_count = 0 ;
		int odd_count = 0 ;
		
		//2] Traverse the array
		for(int i = 0 ; i < array.length ; i ++) {
			if(array[i] % 2 == 0 ) {
				even_count++;
				
			}
			else {
				odd_count++;
			}
		}
		
	System.out.println("The number of even numbers are " + even_count);
	System.out.println("The number of odd numbers are " + odd_count);
		

	}

}
