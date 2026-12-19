class pair implements Comparable<pair>{
    int point;
    int height;
    pair(int point ,int height){
        this.point=point;
        this.height=height;
    }
    public int compareTo(pair p){
        if(this.point==p.point) return Integer.compare(this.height,p.height);
        return Integer.compare(this.point,p.point);
    }
}
class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
    List<List<Integer>> ans=new ArrayList<>();
    List<pair> points=new ArrayList<>();
    PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
    for(int i=0;i<buildings.length;i++){
        int strt=buildings[i][0];
        int end=buildings[i][1];
        int height=buildings[i][2];
        points.add(new pair(strt,-height));
        points.add(new pair(end,height));
    }
    Collections.sort(points);
    int currht=0;
    pq.add(0);
    for(int i=0;i<points.size();i++){
        int point=points.get(i).point;
        int height=points.get(i).height;
        if(height<0) pq.add(-height);
        else pq.remove(height);
        if(currht!=pq.peek()){
            System.out.println(height);
            List<Integer> innerans=new ArrayList<>();
            if(height<0){
                innerans.add(point);innerans.add(-height);
                currht=-height;
            }
            else{
                innerans.add(point);innerans.add(pq.peek());
                currht=pq.peek();
            }
            ans.add(innerans);
        }
    }
    return ans;
    }
}