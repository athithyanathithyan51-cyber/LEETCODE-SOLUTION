class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int n = boxGrid.length;
        int m = boxGrid[0].length;
        char rb[][] = new char[m][n];
        int r2 = rb.length-1;
        int c2 = 0;
        for(char[] ch: rb){
            Arrays.fill(ch,'.');
        }
        for(int r1=n-1;r1>=0;r1--){
            for(int c1=m-1;c1>=0;c1--){
                if(boxGrid[r1][c1] == '#'){
                    rb[r2][c2] = '#';
                    r2--;
                }
                else if(boxGrid[r1][c1] == '*'){
                    rb[c1][c2] = '*';
                    r2 = c1-1;
                }
            }
            r2 = boxGrid[0].length-1;
            c2++;
        }

        return rb;
    }
}