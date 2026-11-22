class Solution {
    public int minStoneSum(int[] piles, int k) {
        int n = piles.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int sum = 0;
        for(int i = 0 ; i < n ; i++){
            pq.add(piles[i]);
            sum += piles[i];
        }
        for(int i = 1 ; i <= k ;i++){
            int curr = pq.poll();
            int remove = curr/2;
            sum -= remove;

            int remain = curr - remove;

            pq.add(remain);
        }
        return sum;
    }
}
//Time Complexity : O(n + k*log(n))
