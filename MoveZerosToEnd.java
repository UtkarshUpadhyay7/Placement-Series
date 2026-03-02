package arraytraversal;

public class MoveZerosToEnd {

	public static void main(String[] args) {
		
		//1] Initialization of an array
		int [] arr = { 0, 1 , 0 , 3 , 12};
		
		// store index
		int index = 0 ; 
         //2] Traverse the array
		for( int i = 0 ; i < arr.length ; i++) {
			if(arr[i] != 0 ) {
				arr[index] = arr[i];
				index++;
			}
		}
		//3] For storing the zeros
		for( int i = index ; i < arr.length ; i++) {
			arr[i]= 0;
		}
		
		//4] For printing
		for(int i = 0; i < arr.length; i++) {
		    System.out.print(arr[i] + " ");
		}
	}

}
