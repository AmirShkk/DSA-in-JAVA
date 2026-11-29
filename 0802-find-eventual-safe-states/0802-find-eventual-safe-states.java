class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
    List<Integer> ans=new ArrayList<>();
    List<List<Integer>> indegree=new ArrayList<>();
    for(int i=0;i<graph.length;i++) indegree.add(new ArrayList<>());
    int [] outdegree=new int[graph.length];
    for(int i=0;i<graph.length;i++){
        outdegree[i]=graph[i].length;
        for(int j=0;j<graph[i].length;j++){
        indegree.get(graph[i][j]).add(i);
        }
    }
    Queue<Integer> que=new LinkedList<>();
    for(int i=0;i<outdegree.length;i++){
        if(outdegree[i]==0){
            que.add(i);
            ans.add(i);
        }
    }
    while(! que.isEmpty()){
        int front=que.remove();
        for(int i=0;i<indegree.get(front).size();i++){
            int ele=indegree.get(front).get(i);
            outdegree[ele]--;
            if(outdegree[ele]==0){
                que.add(ele);
                ans.add(ele);
            }
        }
    }
    Collections.sort(ans);
    return ans;  
    }
}