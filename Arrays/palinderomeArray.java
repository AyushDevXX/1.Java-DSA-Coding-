import java.util.Arrays;

public class palinderomeArray {

    public static boolean isArrPalinderome(int[] arr){
        // arrays ki shallow copy mai sirf nested arrays ka refrence share hota hai 
        int[] oldarr = arr.clone();   //creating the shallow copy

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        // for (int i = 0; i < arr.length; i++) {
        //     if(arr[i] != oldarr[i]){
        //         return false;
        //     }
        // }
        // return true;

        if(Arrays.equals(arr, oldarr)){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,2,1};
        System.out.println(isArrPalinderome(arr));
    }
}
