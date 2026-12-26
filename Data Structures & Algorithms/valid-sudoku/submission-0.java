class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            Set<Character> row = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if (row.contains(board[i][j])) {
                    System.out.println("Row false : " + i + " " + j);
                    return false;
                }
                if (board[i][j] != '.') {
                    row.add(board[i][j]);
                }
            }
        }

        for (int i = 0; i < 9; i++) {
            Set<Character> column = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if (column.contains(board[j][i])) {
                    System.out.println("Column false : " + j + " " + i);
                    return false;
                }
                if (board[j][i] != '.') {
                    column.add(board[j][i]);
                }
            }
        }

        for (int i = 0; i < 9; i++) {
            Set<Character> subBox = new HashSet<>();
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    int row = (i / 3) * 3 + j;
                    int col = (i % 3) * 3 + k;
                    System.out.println(subBox);
                    if (board[row][col] != '.' && subBox.contains(board[row][col])) {
                        System.out.println("Sub false : " + row + " " + col);
                        return false;
                    }
                    subBox.add(board[row][col]);
                }
            }
        }
        return true;
    }
}
