// kahn's algorithm bfs
// class Solution {
//     public boolean canFinish(int numCourses, int[][] prerequisites) {
//     ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
//     int [] indegree=new int[numCourses];
//     for(int i=0;i<numCourses;i++){
//         adj.add(new ArrayList<>());
//     }
//     for(int i=0;i<prerequisites.length;i++){
//         indegree[prerequisites[i][0]]++;
//         adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
//     }
//     Queue<Integer> que=new LinkedList<>();
//     for(int i=0;i<indegree.length;i++){
//         if(indegree[i]==0){
//             que.add(i);
//             numCourses--;
//     }
//     }    
//     while(!que.isEmpty()){
//        int front=que.remove();
//        for(int i=0;i<adj.get(front).size();i++){
//            indegree[adj.get(front).get(i)]--;
//            if(indegree[adj.get(front).get(i)]==0){
//                que.add(adj.get(front).get(i));
//                numCourses--;
//            }
//        }
//     }
//     if(numCourses==0) return true;
//     return false;
//     }
// }
// dfs
class Solution {
    public boolean dfs(int [] visited,ArrayList<ArrayList<Integer>> adj,boolean [] path,int el){
        if(visited[el]==0) visited[el]=1;
        path[el]=true;
        for(int i=0;i<adj.get(el).size();i++){
            int num=adj.get(el).get(i);
            if(path[num]==true) return false;
            else if(visited[num]==0){
            if(!dfs(visited,adj,path,num)) return false;
            }
        }
        path[el]=false;
        return true;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
    ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
    for(int i=0;i<numCourses;i++) adj.add(new ArrayList<>());
    for(int i=0;i<prerequisites.length;i++){
        adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
    }
    int [] visited=new int[adj.size()];
    boolean [] path=new boolean[adj.size()];
    for(int i=0;i<visited.length;i++){
        if(visited[i]==0){
            if(!dfs(visited,adj,path,i)) return false;
        }
    }
    return true;
    }
}