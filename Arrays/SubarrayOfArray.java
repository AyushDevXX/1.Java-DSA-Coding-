public class SubarrayOfArray {

    // function for printing Subarrays of an array
    public static void PrintSubArrays(int[] arr){
        int n = arr.length;
        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                for(int k = i; k <= j; k++){     // i or j ke beech ka track rakhega
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        PrintSubArrays(arr);
    }
}
