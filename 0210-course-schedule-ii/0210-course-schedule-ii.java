class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
    int [] ans=new int[numCourses];
    int k=0;
    int [] inorderDegree=new int[numCourses];
    List<List<Integer>> adjlist=new ArrayList<>();
    for(int i=0;i<numCourses;i++){
        adjlist.add(new ArrayList<>());
    }
    for(int i=0;i<prerequisites.length;i++){
        int course=prerequisites[i][0];
        int preRequisiteCourse=prerequisites[i][1];
        inorderDegree[course]++;
        adjlist.get(preRequisiteCourse).add(course);
    }
    Queue<Integer> que=new LinkedList<>();
    for(int i=0;i<inorderDegree.length;i++){
        if(inorderDegree[i]==0){
            que.add(i);
            ans[k++]=i;
        }
    }
    while(!que.isEmpty()){
        int course=que.remove();
        for(int i=0;i<adjlist.get(course).size();i++){
          int depCourse=adjlist.get(course).get(i);
          inorderDegree[depCourse]--;
          if( inorderDegree[depCourse]==0){
            ans[k++]=depCourse;
            que.add(depCourse);
          }
        }
    }
    if(k==numCourses) return ans;       
    else return new int[0];
    }
}