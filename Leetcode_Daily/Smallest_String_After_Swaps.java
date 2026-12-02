//Approach Using DSU and PriorityQueue O(nlogn *alpha(n))
class Solution {
    class DSU{
        int parent[];
        int size[];

        public DSU(int n){
            this.parent=new int[n];
            this.size=new int[n];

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
                parent[parentY]=parentX;
                size[parentX]+=size[parentY];
            }else{
                parent[parentX]=parentY;
                size[parentY]+=size[parentX];
            }
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();

        DSU dsu=new DSU(n);

        for(List<Integer> pair:pairs){
            int x=pair.get(0);
            int y=pair.get(1);

            dsu.union(x,y);
        }

        Map<Integer,PriorityQueue<Character>> map=new HashMap<>();

        for(int i=0;i<n;i++){
            int root=dsu.find(i);

            map.computeIfAbsent(root,k->new PriorityQueue<>()).offer(s.charAt(i));
        }

        char result[]=new char[n];

        for(int i=0;i<n;i++){
            int root=dsu.find(i);

            result[i]=map.get(root).poll();
        }

        return new String(result);
    }
}
