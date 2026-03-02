package arraytraversal;

public class FrequencyOfElements {

    public static void main(String[] args) {

    	    //1] Initialization of an array
        int [] arr = { 1 , 2 , 3 , 2 , 2 ,4 };

         //2] Consider it is visited or not
        boolean[] visited = new boolean[arr.length];

        //3] Traverse the fix  element
        for(int i = 0 ; i < arr.length ; i++) {
            if(visited[i])
                continue;
            int count = 1;
             
       //4] Traverse the next elements
            for(int j = i + 1 ; j < arr.length ; j++) {
            	//5] Compare
                if(arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(arr[i] + " appears " + count + " times");
        }
    }
}