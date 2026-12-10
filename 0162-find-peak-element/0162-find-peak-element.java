class Solution {
    public int findPeakElement(int[] nums) {
        int [] arr = nums.clone();
        Arrays.sort(arr);
        int max = arr[arr.length-1];
        for(int i=0;i<nums.length;i++){
            if(nums[i]==max){
                return i;
            }
        }
        return -1;
    }
}