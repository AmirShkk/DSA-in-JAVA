class Solution {
    static int[] parentarr;
    static int[] size;
    public int find(int element){
        if(element==parentarr[element]) return element;
        int grpleader=find(parentarr[element]);
        parentarr[element]=grpleader;
        return grpleader;
    }
    public boolean union(int parent,int child){
        int grpleader1=find(parent);
        int grpleader2=find(child);
        if(grpleader1==grpleader2) {
            System.out.println(parentarr[child]);
            return true;
        }
        if(size[grpleader1]>size[grpleader2]){
            parentarr[grpleader2]=grpleader1;
            size[grpleader1]+=1;
        }
        else{
            parentarr[grpleader1]=grpleader2;
            size[grpleader2]+=1;
        }
        return false;
    }
    public int[] findRedundantConnection(int[][] edges) {
    int i=0;
    parentarr=new int[edges.length+1];
    size=new int[edges.length+1];
    for(i=0;i<parentarr.length;i++){
         parentarr[i]=i;
         size[i]=0;
    }
    for(i=0;i<edges.length;i++){
        if(union(edges[i][0],edges[i][1])) break;
    }
    int [] ans=new int[2];
    ans[0]=edges[i][0];ans[1]=edges[i][1];
    return ans;    
    }
}