class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int[] arr = new int[26];
        
        for(int i = 0; i < t.length(); i++){
            char letter = t.charAt(i);
            int index = letter - 'a';
            arr[index]++;
        }

        for(int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            int index = letter - 'a';
            arr[index]--;
        }
        
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != 0) {
                return false;
            }
        }
        return true;
}
}