class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        // Idea #1 is to calculate the sum of the characters which if they are the same means they are anagrams. This won't work since differnt combination of letters can equal the same number.

         // Idea #2 sort the strings alphabetically and if they equal then they are anagrams

        // Idea #3 is to use character count to figure out if they are anagrams

        Map<String, List<String>> map = new HashMap<>();

        for ( String str : strs ) {
            
            // array to represent alphabet count
            int[] count = new int[26];

            for ( char c : str.toCharArray() ) {
                count[c-'a']++;
            }

            String alpha = Arrays.toString(count);

            List<String> list = map.get(alpha);

            if (list == null) {
                list = new ArrayList<>();
                map.put(alpha, list);
            }
            list.add(str);

        }

        return new ArrayList<>(map.values());

    }
}
