class Solution {
    public int maxArea(int[] heights) {
        int low = 0, high = heights.length - 1, result = 0;
        while (low < high) {
            int area = (high - low) * Math.min(heights[low], heights[high]);
            result = Math.max(area, result);
            if (heights[low] <= heights[high]) {
                low++;
            } else {
                high--;
            }
        }
        return result;
    }
}
