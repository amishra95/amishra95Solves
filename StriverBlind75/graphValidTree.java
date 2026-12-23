class Solution {
    public boolean validTree(int n, int[][] edges) {
    
    if(edges.length != n-1){
        return false;
    }
      
        List<List<Integer>> list = new ArrayList<>();
        
      for(int i = 0; i < n ; i++){
        list.add(new ArrayList<>());
      }
        for(int[] e:edges){
            list.get(e[0]).add(e[1]);
            list.get(e[1]).add(e[0]);
        }


        //Bfs of Java
       boolean[] visited = new boolean[n];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(0);
        visited[0] = true;
        int count = 0;

        while(!queue.isEmpty()){
            int node = queue.poll();
            count++;
            for(int next : list.get(node)){
                if(!visited[next]){
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
        return count == n;
        
       
    }
}
