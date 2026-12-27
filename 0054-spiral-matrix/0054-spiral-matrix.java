class Solution {
    public List<Integer> spiralOrder(int[][] arr) {
        int n=arr.length,m=arr[0].length;
        int minr=0,maxr=n-1,minc=0,maxc=m-1;
        List<Integer> ans = new ArrayList<>();
        while(minr<=maxr && maxc>=minc){
        for(int i=minc;i<=maxc;i++){
            ans.add(arr[minr][i]);

        }minr++;
        for(int i=minr;i<=maxr;i++){
            ans.add(arr[i][maxc]);
        }maxc--;
        if(maxr>=minr){
        for(int i=maxc;i>=minc;i--){
            ans.add(arr[maxr][i]);
        }maxr--;

        }
        if(maxc>=minc){
        for(int i=maxr;i>=minr;i--){
            ans.add(arr[i][minc]);
        }minc++;
        }
        }
        return ans;

    }
}