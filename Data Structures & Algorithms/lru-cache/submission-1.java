class LRUCache {
    private Map<Integer,Node> cache;
    private int cap;
    private Node head;
    private Node tail;
    public LRUCache(int capacity) {
        this.cache = new HashMap();
        this.cap = capacity;
        this.head = new Node(0,0);
        this.tail = new Node(0,0);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }
    public void add(Node node){
        Node temp = head.next;
        head.next = node;
        node.prev = head;
        node.next = temp;
        temp.prev = node;
    }
    public void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    public int get(int key) {
        if(cache.containsKey(key)){
            remove(cache.get(key));
            add(cache.get(key));
            return cache.get(key).val;
        }
        else{
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            cache.get(key).val = value;
            remove(cache.get(key));
            add(cache.get(key));
        }
        else{
            cache.put(key,new Node(key,value));
            add(cache.get(key));
            if(cache.size()>cap){
            Node temp = tail.prev;
            remove(temp);
            cache.remove(temp.key);
        }
        }
    }
}
public class Node{
    int key;
    int val;
    Node next;
    Node prev;

    public Node(int key, int val){
        this.key = key;
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}
