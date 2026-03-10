import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
            int[] arr = {5,4,3,2,1};
//            int[] arr = {1,2,3,4,5};
            bubblesort(arr);
            System.out.println(Arrays.toString(arr));
        }

        static void bubblesort(int[] arr){
        boolean swapped;
        // traverse till n-1 (i pointer)
            for(int i =0; i< arr.length -1 ; i++){
                swapped = false;
                // internal loop for element swapping(j pointer)
                for(int j = 1; j < arr.length -i; j++){
                    // swap
                    if(arr[j]< arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swapped = true;
                }
                }

                // if array is sorted, no need to run program, stop it
                if(!swapped){
                    break;
                }
            }
        }
}