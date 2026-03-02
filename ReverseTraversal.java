package arraytraversal;

public class ReverseTraversal {
	public static void main(String[] args) {
		
		//1] Initialization of array
		int [] arr = { 1 , 2 , 3 , 4 , 5 };
		
		//2] Traversing the array
		for(int i = arr.length - 1 ; i >=0  ; i--) {
			System.out.print(arr[i] + " ");
		}
	}

}
