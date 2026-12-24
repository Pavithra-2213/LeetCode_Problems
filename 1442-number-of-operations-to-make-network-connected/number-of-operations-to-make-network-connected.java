class Solution {
    public int findparent(int node,int []parent){
        if(parent[node]==node) return node;
        return parent[node]=findparent(parent[node],parent);
    }
    public void union(int u,int v,int [] parent ,int [] rank){
        int pu=findparent(u,parent);
        int pv=findparent(v,parent);
        if(pu==pv)return; 
        if(rank[pu]<rank[pv]){
            parent[pu]=pv;
        }
        else if(rank[pv]<rank[pu]){
            parent[pv]=pu;
        }
        else{
            parent[pv]=pu;
            rank[pu]++;
        }
    }
    public int makeConnected(int n, int[][] connections) {
        //DSU
        int extra=0;
        int []parent=new int[n];
        int []rank=new int[n];
        for(int i=0;i<n;i++)parent[i]=i;
        for(int [] edge:connections){
            int pu=findparent(edge[0],parent);
            int pv=findparent(edge[1],parent);
            if(pu==pv)extra++;
            else union(pu,pv,parent,rank);
        }
    int comp=0;
    for(int i=0;i<n;i++){
        if(parent[i]==i)comp++;
    }
    if(extra>=comp-1) return comp-1;
     return -1;

}
}