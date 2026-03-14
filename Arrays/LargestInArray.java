public class LargestInArray {
    public static int findLagrestINArray(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int arr[] = {2,3,4,1,7777,88,55,900};
        System.out.println(findLagrestINArray(arr));
    }
}
