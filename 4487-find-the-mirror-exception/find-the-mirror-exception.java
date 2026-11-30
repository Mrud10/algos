class Solution {
    public int findMirrorException(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],reverse(nums[i]));
        }
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(map.get(nums[i]))){
                continue;
            }else{
                return nums[i];
            }
        }
        return -1;

    }
    public int reverse(int num){
        int rev = 0;
        while(num>0){
            int digit = num%10;
            num = num/10;
            rev = rev * 10 + digit;
        }
        return rev;
    }
}



