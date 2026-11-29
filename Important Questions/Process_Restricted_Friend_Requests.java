//Approach Using DSU O(n*m*alpha)
class Solution {
    class DSU{
        int parent[];
        int size[];

        public DSU(int n){
            parent=new int[n];
            size=new int[n];

            for(int i=0;i<n;i++){
                parent[i]=i;
                size[i]=1;
            }
        }

        public int find(int i){
            if(i==parent[i]){
                return i;
            }

            return parent[i]=find(parent[i]);
        }

        public void union(int x,int y){
            int parentX=find(x);
            int parentY=find(y);

            if(parentX==parentY){
                return;
            }

            if(size[parentX]>size[parentY]){
                size[parentX]+=size[parentY];
                parent[parentY]=parentX;
            }else{
                size[parentY]+=size[parentX];
                parent[parentX]=parentY;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int m=requests.length;

        DSU dsu=new DSU(n);
        boolean ans[]=new boolean[m];

        for(int i=0;i<m;i++){
            int u=dsu.find(requests[i][0]);
            int v=dsu.find(requests[i][1]);

            if(u==v){
                ans[i]=true;
                continue;
            }

            boolean canMerge=true;

            for(int temp[]:restrictions){
                int x=dsu.find(temp[0]);
                int y=dsu.find(temp[1]);

                if((x==u && y==v) || (x==v && y==u)){
                    canMerge=false;
                    break;
                }
            }

            if(canMerge){
                dsu.union(u,v);
                ans[i]=true;
            }
        }

        return ans;
    }
}
