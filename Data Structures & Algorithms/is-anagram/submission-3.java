class Solution {
    public boolean isAnagram(String s, String t) {
        
        // quick length check
        if(s.length() != t.length())
            return false;


        /* some ideas are
            If you sort them the values should be the same
            If you count the string characters they will be the same
        */
        // defaults to 0 for each entry
        int[] alphabet = new int[26];

        // loop through both strings adding to array count
        for( int i = 0; i < t.length(); i++ ) {
            alphabet[s.charAt(i) - 'a']++;
            alphabet[t.charAt(i) - 'a']--;
        }

        for( int letter : alphabet ) {
            if( letter != 0 ) {
                return false;
            }
        }
        
        return true;        
    }
}
