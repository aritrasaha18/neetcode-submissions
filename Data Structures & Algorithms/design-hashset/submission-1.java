class MyHashSet {
    boolean[] set;
    public MyHashSet() {
        set = new boolean[1000000];
    }
    
    public void add(int key) {
        if(set[key]==false){
            set[key] = true;
        }
    }
    
    public void remove(int key) {
        set[key]=false;
    }
    
    public boolean contains(int key) {
        if(set[key]==true){
            return true;
        }
        else{
            return false;
        }
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */