import java.util.*;
public class BinarySearchWithLoop {

    // function for binarySearch
    public static int binarySearch(int[] arr, int key){
        int low = 0;
        int high = arr.length - 1;
        
        while (low <= high) {

            int mid = (low + high) / 2;

            if(arr[mid] == key){
                return mid;
            }
            else if(key > arr[mid]){
                low = mid;
            }
            else{
                high = mid;
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the Key: ");
        int key = input.nextInt();
        
        int[] arr = {1,2,3,4,5};
        int result = binarySearch(arr, key);

        if(result == -1){
            System.out.println("there is no such element in the array");
        }
        else{
            System.out.println("the element found at index " + result);
        }

    }
}
