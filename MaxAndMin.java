package arraytraversal;

public class MaxAndMin {

	public static void main(String[] args) {
		
		//1] Initialize the array
		int [] arr = { 7,10,12, 1 ,5};
		int max= arr[0] ;
		int min =  arr[0];
		
		//2] Traverse the array
		for(int i = 0 ; i < arr.length ; i++) {
			if(arr[i] > max) {
				 max = arr[i];
			}
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		System.out.println("The maximum elements are " +max);
		System.out.println("The minimum elements are " +min);

	}

}
