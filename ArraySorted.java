package arraytraversal;

public class ArraySorted {
	public static void main(String[] args) {
		
		//1] Initialization of an array
		//int [] arr = { 5 , 1 , 4 , 3 , 2 };
		int [] arr = {1,2,3,4,5};
		//2] Consider
		boolean isSorted = true;
		
		//3] Traverse the array
		for( int i = 0 ; i < arr.length - 1 ; i++) {
			//4]compare
			if(arr[i] > arr[i+1]) {
				isSorted = false;
				break;
				
			}
		}
		
		//4] For printing
		if(isSorted) {
			System.out.println("Array is sorted");
		}
		else {
			System.out.println("Array is not sorted");
		}
	}

}
