class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
    ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
    int [] indegree=new int[numCourses];
    for(int i=0;i<numCourses;i++){
        adj.add(new ArrayList<>());
    }
    for(int i=0;i<prerequisites.length;i++){
        indegree[prerequisites[i][0]]++;
        adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
    }
    Queue<Integer> que=new LinkedList<>();
    for(int i=0;i<indegree.length;i++){
        if(indegree[i]==0){
            que.add(i);
            numCourses--;
    }
    }    
    while(!que.isEmpty()){
       int front=que.remove();
       for(int i=0;i<adj.get(front).size();i++){
           indegree[adj.get(front).get(i)]--;
           if(indegree[adj.get(front).get(i)]==0){
               que.add(adj.get(front).get(i));
               numCourses--;
           }
       }
    }
    if(numCourses==0) return true;
    return false;
    }
}