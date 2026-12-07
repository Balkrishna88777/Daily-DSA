class Solution {
    public List<Integer> spiralOrder(int[][] mat) {
        List<Integer> ans = new ArrayList<>();

        int top = 0;
        int bottom = mat.length - 1;
        int left = 0;
        int right = mat[0].length - 1;


        while(top <= bottom && left <= right){
            for(int l=left; l<=right; l++){
                ans.add(mat[top][l]);
            }top++;

            for(int l = top; l<=bottom; l++){
                ans.add(mat[l][right]);
            }right--;

            if(top <= bottom){
                for(int l = right; l>=left; l--){
                    ans.add(mat[bottom][l]);
                }bottom--;
            }

            if(left <= right){
                for(int l = bottom; l>=top; l--){
                    ans.add(mat[l][left]);
                }left++;
            }
        }
        return ans;
    }
}