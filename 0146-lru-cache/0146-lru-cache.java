class node{
    int val;
    int key;
    node prev;
    node next;
    node(int key,int val){
        this.key=key;
        this.val=val;
    }
}
class LRUCache {
    HashMap<Integer,node> hm;
    node head;node tail;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        this.head=new node(-1,-1);
        this.tail=new node(-1,-1);
        this.hm=new HashMap<>();
        this.head.next=tail;
        this.tail.prev=head;
    }
    
    public int get(int key) {
        if(!hm.containsKey(key)) return -1;
        node n=hm.get(key);
        //disconnecting
        n.next.prev=n.prev;
        n.prev.next=n.next;
        // adding at end;
         n.next=tail;
         n.prev=tail.prev;
         tail.prev=n;
         n.prev.next=n;

         return n.val;
    }
    
    public void put(int key, int value) {
        node n=new node(key,value);
        if(hm.containsKey(key)){
        node t=hm.get(key);
         //removing
         t.next.prev=t.prev;
         t.prev.next=t.next;
         // adding at end
         n.next=tail;
         n.prev=tail.prev;
         tail.prev=n;
         n.prev.next=n;

         hm.put(key,n);
         return;
         }
        else if(hm.size()==capacity){
            node t=head.next;
            head.next=t.next;
            t.next.prev=head;
            hm.remove(t.key);
        }
        hm.put(key,n);
        n.next=tail;
        n.prev=tail.prev;
        tail.prev=n;
        n.prev.next=n;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */