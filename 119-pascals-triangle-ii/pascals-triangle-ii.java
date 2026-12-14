class Solution {
    public List<Integer> getRow(int n) {
        // List<Integer> ans = new ArrayList<>();
        // ans.add(1);
        // long temp = 1;
        // for(int i=1,up=r,down=1;i<=r;i++,up--, down++){
        //     temp=temp*up/down;
        //     ans.add((int)temp);
        // }
        // return ans;

        List<List<Integer>>ans = new ArrayList<>();

        for(int i=0; i<=n; i++){
            List<Integer> row = new ArrayList<>();
            for(int j=0; j<=i; j++){
                if(j==0 || j==i){
                    row.add(1);
                }else{
                    int temp = ans.get(i-1).get(j-1) + ans.get(i-1).get(j);
                    row.add(temp);
                }
            }
            ans.add(row);
        }
        return ans.get(n);
    }
}