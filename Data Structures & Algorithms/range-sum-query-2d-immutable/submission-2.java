class NumMatrix {

    private int[][] matrix;

    public NumMatrix(int[][] matrix) {
        this.matrix = matrix;
        for(int i = 0;i<matrix.length;i++) {
            int sum = 0;
            for(int j = 0;j<matrix[0].length;j++) {
                sum +=this.matrix[i][j];
                this.matrix[i][j] = sum;
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        int sum = 0;
        for(int c = row1;c<=row2;c++) {
            if(col1 == 0) {
                sum += matrix[c][col2];
            } else {
                sum += matrix[c][col2] - matrix[c][col1-1];
            }
        }
        return sum;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */