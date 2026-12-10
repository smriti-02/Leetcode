class Solution {
    public String sort(String str){
        char[] arr = str.toCharArray();
        Arrays.sort(arr);
        String s = new String(arr);
        return s;
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        if(strs.length == 0){
            res.get(0).add("");
        }
        HashMap<String , List<String>> map = new HashMap<>();
        for(int i = 0; i<strs.length; i++){
            String s = sort(strs[i]);
            if(map.containsKey(s)){
                map.get(s).add(strs[i]);
            }
            else{
                List<String> li = new ArrayList<>();
                li.add(strs[i]);
                map.put(s , li);
            }
        }
        for(Map.Entry<String, List<String>> entry: map.entrySet()){
            res.add(entry.getValue());
        }
        return res;
    }
}