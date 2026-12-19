/**PSEUDOCODE
**Create an empty hashset called seen. 
* Hashsets stores unique values and helps with checking for membership.
* For each loop and check if the number already exists
* choose the for each loop coz for syntax. brute force will require nested forloops 
* Space complexity: 0(n)    Time complexity: 0(n) 
* Brute force : time complexity ( O(n^2)); space complexity: O(1)
**/


class Solution {
    public boolean hasDuplicate(int[] nums) {

    HashSet<Integer> seen = new HashSet<>();

    for (int num: nums){
        if (seen.contains(num)){
            return true;
        }
    seen.add(num);
    
    }
    
    return false;


    }
}

  