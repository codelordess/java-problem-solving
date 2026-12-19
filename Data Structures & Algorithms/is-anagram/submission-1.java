/**
* Check if string lengths are different
* Create HashMap countS
* Create HashMap countT
* Create a single traditional for loop
* Get character from s
* Get character from t
* Update frequency in countS
* Update frequency in countT
* Return comparison of both HashMaps

*
**/
class Solution {

    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap <Character, Integer> countS = new HashMap<>();
        HashMap <Character, Integer> countT = new HashMap<>();

        for (int i = 0; i< s.length(); i++){

            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            countS.put (ch1, countS.getOrDefault(ch1, 0) + 1);
            countT.put (ch2, countT.getOrDefault(ch2, 0) + 1);
            
        }
    return countS.equals(countT);
    
    }
}
