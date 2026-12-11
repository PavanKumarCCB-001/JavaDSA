class Solution {

    boolean BS(int[][] mat, int low, int high, int target) {
        if (low <= high) {
            int mid = (low + high) / 2;

            int row = mid / mat[0].length, col = mid % mat[0].length;
            
            if (mat[row][col] == target)
                return true;
            else if (mat[row][col] > target)
                return BS(mat, low, mid - 1, target);
            else
                return BS(mat, mid + 1, high, target);
        }
        return false;
    }
    public boolean searchMatrix(int[][] matrix, int target) {
        return BS(matrix, 0, (matrix.length * matrix[0].length) - 1, target);
    }
}