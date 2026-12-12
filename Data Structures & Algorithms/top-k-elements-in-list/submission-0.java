class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Since numbers can be huge a map may not make sense
        Map<Integer, Integer> count = new HashMap<>();

        for ( int i = 0; i < nums.length; i++ ) {
            count.put(nums[i], count.getOrDefault(nums[i], 0) + 1);
        }

        int[] mostFrequent = new int[k];
        
        for ( int j = 0; j < k; j++ ) {
            // get the k max values
            int maxKey = 0;
            int maxCount = -1;

            for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
                if (entry.getValue() > maxCount) {
                    maxCount = entry.getValue();
                    maxKey = entry.getKey();
                }
            }

            mostFrequent[j] = maxKey;
            count.remove(maxKey);
        }
        return mostFrequent;
    }
}
