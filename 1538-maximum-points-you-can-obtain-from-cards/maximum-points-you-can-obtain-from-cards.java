class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum=0;
        int n=cardPoints.length;
        for(int i=0;i<k && i<n;i++){
            sum+=cardPoints[i];
        }
        int max=sum;
        int left=k-1,right=n-1;
        while(right>=n-k && left>=0 && left<n){
            sum+=cardPoints[right];
            sum-=cardPoints[left];
            System.out.println(sum);
            right--;
            left--;
            max=Math.max(sum,max);
        }
        return max;
    }
}