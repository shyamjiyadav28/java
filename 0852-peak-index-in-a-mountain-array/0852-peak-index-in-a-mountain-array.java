class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int [] num = arr.clone();
        Arrays.sort(num);
        int max =  num[num.length-1];
        for(int i =0;i <arr.length;i++){
            if(arr[i]==max){
                return i;
            }
        }
        return -1;
        
    }
}