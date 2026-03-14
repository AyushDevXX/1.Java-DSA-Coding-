public class ReverseArray {
    public static void printArray(int[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void reversingArray(int arr[]){
        int start = 0;
        int end = arr.length - 1;
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
            // printArray(arr);
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        reversingArray(arr);
        printArray(arr);
    }
}
