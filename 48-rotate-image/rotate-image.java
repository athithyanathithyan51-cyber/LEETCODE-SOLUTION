class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int j=0;j<n;j++){
            int k = 0;
            int r = n-1;
            while(k<r){
                int temp = matrix[j][k];
                matrix[j][k] = matrix[j][r];
                matrix[j][r] = temp;
                
                k++;
                r--;
            }
            
        }
    }
}