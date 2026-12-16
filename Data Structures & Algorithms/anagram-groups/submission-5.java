class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap();
        for(String str:strs){
            int[] count = new int[26];
            for(int i = 0;i<str.length();i++){
                count[str.charAt(i)-'a']++;
            }
            String countS = Arrays.toString(count);
            if(!map.containsKey(countS)){
                List<String> list = new ArrayList();
                list.add(str);
                map.put(countS,list);
            }
            else{
                map.get(countS).add(str);
            }
        }
        List<List<String>> result = new ArrayList();
        for(List<String> res:map.values()){
            result.add(res);
        }
        return result;
    }
}
