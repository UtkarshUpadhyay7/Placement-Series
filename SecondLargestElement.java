package arraytraversal;

public class SecondLargestElement {
    public static void main(String[] args) {
        
    	//1] Initialization of Array
        int[] arr = { 7, 5 , 9 , 3 , 5 };
        
        //2] Consider
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        
        //3] Traversing of array
        for(int i = 0 ; i < arr.length ; i++) {
            //4] Core logic
            if(arr[i] > max) {
                secondMax = max;
                max = arr[i];
            }
            else if(arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }
        }
        
        //5] Avoid duplicates
        if(secondMax == Integer.MIN_VALUE) {
            System.out.println("No second largest element");
        } else {
            System.out.println("Second Largest Element is " + secondMax);
        }
    }
}