class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adjList = convertIntoAdjList(times,n); 
        int[] dist = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[k-1]=0;
        PriorityQueue<int[]> q = new PriorityQueue<>((a,b)->a[1]-b[1]);
        q.offer(new int[]{k-1,0});

        while(!q.isEmpty()){
            int[] element = q.poll();
            int node = element[0];
            int distance = element[1];

            for(int[] neighbor : adjList.get(node)){
                int neighborNode = neighbor[0];
                int weight = neighbor[1];
                if(dist[neighborNode]> distance + weight){
                    dist[neighborNode] =  distance + weight;
                    q.offer(new int[]{neighborNode,distance + weight});
                }
            }
        }
        int max=0;
        for(int weight : dist){
            if(weight == Integer.MAX_VALUE){return -1;}
            max = Math.max(max,weight);
        }
        return max;
    }

    public List<List<int[]>> convertIntoAdjList(int[][] times,int n){
        List<List<int[]>> result= new ArrayList<>();
        for(int i=0 ;i <= n;i++){
            result.add(new ArrayList<>());
        } 
        for(int[] edge : times){
            int from = edge[0];
            int to = edge[1];
            int dist = edge[2];
            result.get(from-1).add(new int[]{to-1,dist});
        }
        return result;
    }

}