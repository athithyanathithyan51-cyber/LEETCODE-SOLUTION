class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum = 0;
        int n = cardPoints.length;
        for(int i=0;i<n;i++){
            sum+=cardPoints[i];
        }
       
        int min_sum = Integer.MAX_VALUE;
        for(int i=0;i<n-(n-k)+1;i++){
             int sum2 = 0;
            for(int j=i;j<n-k+i;j++){
                sum2 += cardPoints[j];
            }
            min_sum = Math.min(min_sum,sum2);
        }
        return sum - min_sum;
    }
}