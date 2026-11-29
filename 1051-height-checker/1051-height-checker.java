class Solution {
    public int heightChecker(int[] heights) {
        int [] exp = heights.clone();
        Arrays.sort(exp);
        int count =0;
        int n = heights.length;
        for(int i =0;i<n;i++){
            if(heights[i] != exp[i]){
                count++;
            }
        }
        return count;
        
    }
}