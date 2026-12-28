class Solution {
    boolean canDo(int[][]matrix,int mid,int k){
        int r=matrix.length-1,c=0;
        int count=0;
        while(r>=0 && c<matrix.length){
            if(mid>=matrix[r][c]){
                count+=r+1;
                c++;
                if(count>=k)
                    return true;
            }
            else{
                r--;
            }
        }
        return false;
    }
    public int kthSmallest(int[][] matrix, int k) {
        int left=matrix[0][0],right=matrix[matrix.length-1][matrix.length-1];
        while(left<right){
            int mid=left+(right-left)/2;
            if(canDo(matrix,mid,k)){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
}