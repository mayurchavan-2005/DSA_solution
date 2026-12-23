class Solution {
    public int[] sortedSquares(int[] nums) {
       int n = nums.length;
       int[] square = new int[n];
       int left = 0;
       int right = n-1;
       for(int i = n-1;i>=0;i--){
       int leftsquare = nums[left]*nums[left];
       int rightsquare =nums[right]*nums[right];
       
       if(leftsquare>rightsquare){
       square[i]= leftsquare;
       left++;
       }else{
       square[i]=rightsquare;
       right--;
        }
      
       }
      return square;
    
    }
}