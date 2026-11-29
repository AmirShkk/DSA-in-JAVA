class Solution {
    public boolean bfs(int [] visited ,int [][] graph,int ele){
    Queue<Integer> que=new LinkedList<>();
    que.add(ele);
    visited[ele]=1;
    while(!que.isEmpty()){
        int front=que.remove();
        int status=visited[front];
        for(int el:graph[front]){
            if(visited[el]==0){
                que.add(el);
                if(status==1) visited[el]=2;
                else visited[el]=1;
            }
            else if(status==visited[el]) return false;
        }
    }
    return true;
    }
    public boolean isBipartite(int[][] graph) {
    int [] visited=new int[graph.length];
    for(int i=0;i<graph.length;i++){
        if(visited[i]==0){
            if(!bfs(visited,graph,i)) return false;
        }
    }
    return true;   
    }
}