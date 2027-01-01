class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[0],b[0])
        );

        int n = nums.length; 

        for(int i = 0;  i < n; i++){

            int cur = nums[i];

            if(pq.size() < k){
                pq.add(new int[]{cur,i});
            }
            else{
                int[] curMin = pq.peek();
                if(curMin[0] < cur){
                    pq.poll();
                    pq.add(new int[]{cur,i});
                }
            }
        }

        List<int[]> res = new ArrayList<>(pq);

        res.sort((a,b)->(a[1]-b[1]));

        int[] arr = new int[res.size()];

        for(int i = 0; i < arr.length; i++){
            arr[i] = res.get(i)[0];
        }

        return arr; 
    }
}