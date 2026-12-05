class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> adj = new HashMap<>();
        for(int i=0;i<flights.length;i++){
            adj.computeIfAbsent(flights[i][0], p -> new ArrayList<>()).add(new int[]{flights[i][1], flights[i][2]});
        }
        int dist[] = new int[n];
        Arrays.fill(dist, (int)(1e9));
        Queue<int[]> q = new LinkedList<>(); // node, cost, stops
        q.add(new int[]{src, 0, 0});
        dist[src] = 0;
        while(!q.isEmpty()){
            int ele[] = q.poll();
            for(int nei[]:adj.getOrDefault(ele[0], Collections.emptyList())){
                int cost = ele[1] + nei[1];
                if(cost < dist[nei[0]] && ele[2]<=k){
                    dist[nei[0]] = cost;
                    q.add(new int[]{nei[0], cost, ele[2]+1});
                }
            }
        }
        return dist[dst] == (int)(1e9) ? -1 : dist[dst];
    }
}
