class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap();
        List<List<String>> result = new ArrayList();
        for(String str:strs){
            int[] temp = new int[26];
            for(int i = 0;i<str.length();i++){
                temp[str.charAt(i)-'a']++;
            }
            String val = Arrays.toString(temp);
            if(!map.containsKey(val)){
                List<String> res = new ArrayList();
                res.add(str);
                map.put(val,res);
            }
            else{
                map.get(val).add(str);
            }
        }
        for(List<String> vals:map.values()){
            result.add(vals);
        }
        return result;
    }
}
