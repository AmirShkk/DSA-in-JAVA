class Solution {
    int [] parentarr;
    int [] size;
    public int find(int element){
        if(element==parentarr[element]) return element;
        int parent=find(parentarr[element]);
        parentarr[element]=parent;
        return parent;
    }
    public void union(int element1,int element2){
     int parent1=find(element1);
     int parent2=find(element2);
     if(parent1==parent2)return;
     if(size[parent1]>=size[parent2]){
        parentarr[parent2]=parent1;
        size[parent1]+=size[parent2];
     }
     else{
        parentarr[parent1]=parent2;
        size[parent2]+=size[parent1];
     }
    }
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
    parentarr=new int[accounts.size()];
    size=new int[accounts.size()];
    for(int i=0;i<parentarr.length;i++) {
        size[i]=1;
        parentarr[i]=i;
    }
    HashMap<String,Integer> hm=new HashMap<>();
    for(int i=0;i<accounts.size();i++){
        for(int j=1;j<accounts.get(i).size();j++){
            String email=accounts.get(i).get(j);
            if(hm.containsKey(email)){
                int existpar=hm.get(email);
                union(i,existpar);
            }
            else hm.put(email,i);
        }}
    List<List<String>> ans=new ArrayList<>();
    for(int i=0;i<accounts.size();i++) ans.add(new ArrayList<>());
    for(int i=0;i<accounts.size();i++){
        for(int j=1;j<accounts.get(i).size();j++){
            String email=accounts.get(i).get(j);
            if(hm.containsKey(email)){
              int el=find(hm.remove(email));
              if(ans.get(el).size()==0) ans.get(el).add(accounts.get(i).get(0));
              ans.get(el).add(email);
        }
        }}
    int i=0;
    while(i<ans.size()) {
        if(ans.get(i).size()==0){
             ans.remove(i);
             continue;
        }
        Collections.sort(ans.get(i).subList(1,ans.get(i).size()));
        i++;
    }
    return ans;
    }
}