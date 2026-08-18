class Solution {
    public int findCircleNum(int[][] isConnected) {
       int n=isConnected.length;
       int count=0;
       boolean[] visited=new boolean[n];
       for(int i=0;i<n;i++){
        if(!visited[i]){
            bfs(isConnected,i,visited,n);
            count++;
        }
       }
       return count;
    }

    public void bfs(int[][] isConnected,int src,boolean[] visited,int n){
        Queue<Integer> que=new LinkedList<>();
        que.offer(src);
        visited[src]=true;
        while(!que.isEmpty()){
            int node=que.poll();
            for(int i=0;i<n;i++){
                if(!visited[i] && isConnected[node][i]==1){
                    visited[i]=true;
                    que.offer(i);
                }
            }
        }
    }
  
}