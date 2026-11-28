class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int[] a = new int[m];
        int[] b = new int[n];
        int c=0;
        for (int i = 0; i < indices.length; i++) {
            a[indices[i][0]]++;
            b[indices[i][1]]++;
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++)
            {
                if((a[i]+b[j])%2!=0)
                    c++;
            }
        }        
        return c;
    }
}