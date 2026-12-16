class TimeMap {
    private Map<String,TreeMap<Integer,String>> map;
    public TimeMap() {
        map = new HashMap();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)){
            TreeMap<Integer,String> tmap =new TreeMap();
            tmap.put(timestamp,value);
            map.put(key,tmap);
        }
        else{
            map.get(key).put(timestamp, value);
        }
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)){
            return "";
        }
        TreeMap<Integer, String> tmap = map.get(key);
        Integer floorTimeStamp = tmap.floorKey(timestamp);

        if(floorTimeStamp==null){
            return "";
        }
        return tmap.get(floorTimeStamp);
    }
}
