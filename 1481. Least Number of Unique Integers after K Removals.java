class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
         HashMap<Integer, Integer> map = new HashMap<>();
         for (int val : arr) {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }
        List<Integer> list = new ArrayList<>(map.values());

        Collections.sort(list);
        int count = list.size();
        for (int freq : list) {
            if (k >= freq) {
                k = k - freq;
                count--;
            } else {
                break;
            }
        }
        return count;
    }
}
