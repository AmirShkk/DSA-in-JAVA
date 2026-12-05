// class Solution {
//     public void bfs(int el,int [] visited,int [][] isConnected){
//         Queue<Integer> que=new LinkedList<>();
//         que.add(el);
//         visited[el]=1;
//         while(!que.isEmpty()){
//          int i=que.remove();
//             for(int j=0;j<isConnected[i].length;j++){
//                if(isConnected[i][j]==1 && visited[j]!=1){
//                 que.add(j);
//                 visited[j]=1;
//                }
//             }
//             }

//     }
//     public int findCircleNum(int[][] isConnected) {
//     int [] visited=new int[isConnected.length];
//     int count=0;
//     for(int i=0;i<isConnected.length;i++){
//      if(visited[i]!=1){
//        bfs(i,visited,isConnected);
//        count++;
//     }
//     }
    
//     return count;
//    }
// }
class Solution {
    static int [] parentarr;
    static int [] size;
    public int find(int element){
        if(element==parentarr[element]) return element;
        int grpleader=find(parentarr[element]);
        parentarr[element]=grpleader;
        return grpleader;
    }
    public void union(int parent,int child){
        int grpleader1=find(parent);
        int grpleader2=find(child);
        if(size[grpleader1]>size[grpleader2]){
            parentarr[grpleader2]=grpleader1;
            size[grpleader1]+=size[grpleader2];
        }
        else{
             parentarr[grpleader1]=grpleader2;
             size[grpleader2]+=size[grpleader1];
    }
    }
    public int findCircleNum(int[][] isConnected) {
    int n=isConnected.length;
    parentarr=new int[n+1];
    size=new int[n+1];
    for(int i=0;i<n;i++){
        parentarr[i]=i;
        size[i]=1;
    }
    for(int i=0;i<n;i++){
        for(int j=0;j<isConnected[i].length;j++){
           if(i==j) continue;
           if(isConnected[i][j]==1){
           union(i+1,j+1);
           }
        }
    }
    int count=0;
    for(int i=0;i<parentarr.length;i++){
        if(i==parentarr[i]) count++;
    }
    return count;
   }
}