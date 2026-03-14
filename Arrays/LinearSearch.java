public class LinearSearch{

    public static int linearSearch(int[] arr, int key){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {4,3,5,7,8};
        int key = 4;
        int result = linearSearch(arr,key);
        if(result == -1){
            System.out.println("given element not found in the array");
        }
        else{
            System.out.println("key is found at index " + result);
        }
    }
}