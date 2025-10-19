public class Solution {
  public static int maximumProduct(int[] nums) {
    int temp = 0, prod = 0;
    //
    if(nums.length == 3){
        return nums[0]*nums[1]*nums[2];
    }
    //
    for(int i=0;i<nums.length;i++){
        if(nums[i] < 0){
            nums[i] = (int)Math.abs(nums[i]);
        }
    }
    //
    for(int i=0;i<nums.length-1;i++){
        temp = nums[i];
        for(int j=i+1;j<nums.length;j++){
            if(nums[j] > nums[i]){
                nums[i] = nums[j];
                nums[j] = temp;
                temp = nums[i];
            }
        }
    }
    //
    prod = nums[0]*nums[1]*nums[2];
    return prod;
}

public static void main(String[] args) {
  int ar[] = {-100, -3, -2, -1};
  int prod = maximumProduct(ar);
  System.out.println(prod);
}
}
