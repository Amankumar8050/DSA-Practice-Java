class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length ;
        int i = 0 ;
        int j = nums.length - 1 ;
        int result[] = new int [n];
        int k = nums.length-1;

        while ( i <= j ){
            int left = nums[i] * nums[i] ;
            int right = nums[j] * nums[j] ;

            if(left > right) {
                result[k] = left;
                i++;
            }else{
                result[k] = right;
                j--;
            }
            k--;
        }
        return result;
    }
}