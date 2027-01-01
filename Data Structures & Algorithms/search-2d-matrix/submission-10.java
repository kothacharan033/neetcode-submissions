class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        Boolean breakLoop = false;;
        for (int i = 0; i < matrix.length; i++) {
            if(breakLoop) {
                return false;
            }
            if (target == matrix[i][0]) {
                return true;
            } else if (target == matrix[i][matrix[i].length - 1]) {
                return true;
            } else if (target < matrix[i][matrix[i].length - 1] && target > matrix[i][0]) {
                int low = 0, high = matrix[i].length - 1;
                breakLoop = true;
                while (low < high) {
                    int mid = low + (high - low) / 2;
                    if (matrix[i][mid] == target) {
                        return true;
                    } else if (matrix[i][mid] < target) {
                        low++;
                    } else {
                        high--;
                    }
                }
            }
        }
        return false;
    }
}
