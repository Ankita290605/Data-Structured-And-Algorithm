class Solution {
    public long maxProduct(int[] nums) {
        int[] arr = new int[nums.length];
        for(int i=0;i<arr.length;i++){
            arr[i] = Math.abs(nums[i]);
        }
        Arrays.sort(arr);

        long r = (long) arr[arr.length-1]*arr[arr.length-2];

        return r*100000;

    }
}