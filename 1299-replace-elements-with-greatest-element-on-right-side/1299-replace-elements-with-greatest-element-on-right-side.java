class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length; 
        if(n==1){
            arr[0] = -1; 
            return arr; 
        }
        int maxEle = arr[n-1];
        arr[n-1] = -1; 

        for(int i = n-1-1; i >= 0; i--){
            int cur = arr[i];
            arr[i] = maxEle; 
            maxEle = Math.max(cur,maxEle);
        }
        return arr; 
    }
}