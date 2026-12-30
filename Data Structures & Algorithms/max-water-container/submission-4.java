class Solution {
    public int maxArea(int[] heights) {
        // int maxArea = 0;
        // for (int i = 0; i < heights.length - 1; i++) {
        //     int minHeight = heights[i];
        //     int intHeight = heights[i];
        //     for (int j = i + 1; j < heights.length; j++) {
        //         minHeight = Math.min(intHeight, heights[j]);
        //         int width = j - i;
        //         maxArea = Math.max(minHeight * width, maxArea);
        //     }
        // }
        // return maxArea;
        int low = 0, high = heights.length - 1, result = 0;
        while(low < high) {
            int area = (high - low) * Math.min(heights[low], heights[high]);
            result = Math.max(area, result);
            if(heights[low] <= heights[high]) {
                low++;
            } else {
                high--;
            }
        }
        return result;
    }
}
