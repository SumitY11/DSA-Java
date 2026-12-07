class Solution {
    public int maxProduct(int[] nums) {
        int product = nums[0];
        int maxProduct = nums[0];
        int minProduct = nums[0];

        for(int i = 1; i<nums.length; i++){
            int tempMax = maxProduct;
            int tempMin = minProduct;

            maxProduct = Math.max(nums[i], Math.max(tempMax * nums[i], tempMin * nums[i]));
            minProduct = Math.min(nums[i], Math.min(tempMax * nums[i], tempMin * nums[i]));

            product = Math.max(product, maxProduct);
        }

        return product;
    }
}