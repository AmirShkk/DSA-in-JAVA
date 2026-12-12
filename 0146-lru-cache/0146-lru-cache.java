class pair{
    int key;int val;
    pair(int key,int val){
        this.key=key;
        this.val=val;
    }
}
class LRUCache {
    HashMap<Integer,pair> hm;
    LinkedList<pair> ll;
    int capacity;
    public LRUCache(int capacity) {
        hm=new HashMap<>();
        ll=new LinkedList<>();
        this.capacity=capacity;
    }
    
    public int get(int key) {
     if(!hm.containsKey(key)) return -1;
     pair p=hm.get(key);
     ll.remove(p);
     ll.offerLast(p);
     return ll.getLast().val;
    }
    
    public void put(int key, int value) {
       pair p=new pair(key,value);
       if(hm.containsKey(key)){
          ll.remove(hm.get(key));
       } 
       else if(hm.size()==capacity){
        pair t=ll.removeFirst();
        int keyoft=t.key;
        hm.remove(keyoft);
       }
       hm.put(key,p);
       ll.offerLast(p);
  }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */