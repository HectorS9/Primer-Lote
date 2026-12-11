class Solution1{
    public int[] twoSum(int[] nums, int target){
    
    int [] salida=new int[2];
    for (int i=0;i<nums.length;i++){
        for(int j=i+1;j<nums.length;j++){
        if(nums[i]+nums[j]==target){
            salida[0]=i;
            salida[1]=j;
            }
        }
    }
    return salida;
}
}
        