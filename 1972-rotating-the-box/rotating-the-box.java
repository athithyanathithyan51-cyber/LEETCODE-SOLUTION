class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int r1 = boxGrid.length;
        int c1 = boxGrid[0].length;
        char rb[][] = new char[c1][r1];
        int r2 = rb.length-1;
        int c2 = 0;
        for(char[] ch: rb){
            Arrays.fill(ch,'.');
        }
        for(int i=r1-1;i>=0;i--){
            for(int j=c1-1;j>=0;j--){
                if(boxGrid[i][j] == '#'){
                    rb[r2][c2] = '#';
                    r2--;
                }
                else if(boxGrid[i][j] == '*'){
                    rb[j][c2] = '*';
                    r2 = j-1;
                }
            }
            r2 = boxGrid[0].length-1;
            c2++;
        }

        return rb;
    }
}