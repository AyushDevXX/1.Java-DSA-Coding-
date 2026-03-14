public class MaximumSubarraySum {

    public static void maxSubArraySum(int[] arr){
        int n = arr.length;
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        
        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                currSum = 0;      // again set the subarray to zero here.
                for(int k = i; k <= j; k++){
                    currSum = currSum + arr[k];
                }
                System.out.println(currSum);
                if(currSum >= maxSum){
                    maxSum = currSum;
                }
            }
        }
        System.out.println("the max sum is : "+ maxSum);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        maxSubArraySum(arr);
    }
}




