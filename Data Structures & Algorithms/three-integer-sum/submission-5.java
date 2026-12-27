class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++) {
            List<Integer> list = new ArrayList<>();
            int first = nums[i];
            int x = i+1, y = nums.length - 1;
            if(nums[i] > 0) break;
            if(i > 0 && nums[i] == nums[i-1]) continue;
            while(x < y) {
                int sum = first + nums[x] + nums[y];
                if(sum > 0) {
                    y--;
                } else if (sum < 0) {
                    x++;
                } else {
                    list.add(first);
                    list.add(nums[x]);
                    list.add(nums[y]);
                    result.add(list);
                    x++;
                    y--;
                    list = new ArrayList<>();
                    while (x < y && nums[x] == nums[x - 1]) {
                        x++;
                    }
                }
            }
        }
        return result;
    }
}
