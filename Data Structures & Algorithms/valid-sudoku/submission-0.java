class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] rows = new HashSet[9];
        Set<Character>[] cols = new HashSet[9];
        Set<Character>[] boxes = new HashSet[9];

        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char val = board[r][c];

                // Reject anything outside '1' to '9'
                // (If building an incomplete puzzle, use: if (val == '.') continue;)

                if (val == '.') {
                    continue;
                }
                if (val < '1' || val > '9') {
                    return false;
                }

                int boxIndex = (r / 3) * 3 + (c / 3);

                // Check row, column, and 3x3 box simultaneously
                if (!rows[r].add(val) || !cols[c].add(val) || !boxes[boxIndex].add(val)) {
                    return false;
                }
            }
        }
        return true;
    }
}
