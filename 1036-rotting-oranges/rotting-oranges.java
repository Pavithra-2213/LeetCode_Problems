class Pair{
    int r;
    int c;
    Pair(int r,int c){
        this.r=r;
        this.c=c;
           }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<Pair>q=new LinkedList<>();
        int [][]visited=new int [m][n];
        int cnt=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.offer(new Pair(i,j));
                    visited[i][j]=1;
                }
                if(grid[i][j]==1)cnt++;
            }}
                int [] drow={-1,0,1,0};
                int [] dcol={0,1,0,-1};
                int c=0;
                while(!q.isEmpty()){
                    int s=q.size();
                    boolean flag=false;
                    c++;
                    for(int k=0;k<s;k++){
                        int row=q.peek().r;
                        int col=q.peek().c;
                        q.poll();
                        for(int d=0;d<4;d++){
                            int nrow=row+drow[d];
                            int ncol=col+dcol[d];
                            if(nrow>=0 &&nrow<=m-1 && ncol>=0 && ncol<=n-1 && grid[nrow][ncol]==1 && visited[nrow][ncol]==0){
                                q.offer(new Pair(nrow,ncol));
                                visited[nrow][ncol]=1;
                                cnt--;
                                flag=true;
                            }
                        }
                    }
                    if(!flag)c--;
                }
                if(cnt>0) return -1;
                else return c;
            }
        }