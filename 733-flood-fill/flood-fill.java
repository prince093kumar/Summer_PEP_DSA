class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int[] dx={0,0,-1,1};
        int[] dy={-1,1,0,0};
        int m=image.length;
        int n=image[0].length;
        int stColor=image[sr][sc];
        if(stColor==color){
            return image;
        }
        Queue<int[]> que=new LinkedList<>();
        que.offer(new int[]{sr,sc});
        image[sr][sc]=color;
        while(!que.isEmpty()){
            int[] curr=que.poll();
            int r=curr[0];
            int c=curr[1];
            for(int i=0;i<4;i++){
                int nr=r+dx[i];
                int nc=c+dy[i];
                if(nr>=0 && nr<m && nc>=0 && nc<n && image[nr][nc]==stColor){
                    image[nr][nc]=color;
                    que.offer(new int[]{nr,nc});
                }
            }
        }
        return image;
    }
}