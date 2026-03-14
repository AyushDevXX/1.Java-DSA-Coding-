public class BinarySearchRecursive {

    // function for recursive binarySearch
    public static int binarySearch(int[] arr, int low, int high,int key){
        if(low <= high){

            int mid = (low + high) / 2;  // calculate the mid

            if(arr[mid] == key){
                return mid;
            }
            else if(key > arr[mid]){
                return binarySearch(arr, mid + 1, high, key);
            }
            else{
                return binarySearch(arr, low, mid - 1, key);
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,5,7,9};
        int low = 0;
        int high = arr.length - 1;
        int key = 5;
        int result = binarySearch(arr, low, high, key);
        System.out.println(result);
    }
}
