package arraytraversal;

public class SumOfElements {
	public static void main(String[] args) {
		
		//1] Initialize the array
		int [] arr = { 1 , 2 , 3 , 4 , 5 };
	    int sum = 0 ;
		
		//2] Traverse the array
		for( int i = 0 ; i < arr.length ; i++) {
			 sum =  sum +  arr[i];
		}
	    System.out.println(sum);
	}

}
