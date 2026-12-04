class Solution {
    public boolean hasDuplicate(int[] nums) {

        Hashtable <Integer,Integer> myHashTable = new Hashtable<>();
        for(int i = 0; i < nums.length; i ++){
            myHashTable.put(nums[i],myHashTable.getOrDefault(nums[i],0)+1);
        }
        for(Integer i : myHashTable.values()){
            if(i > 1){
                return true;
            }
        }
        return false;
    }
}