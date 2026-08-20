class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> list = new ArrayList<>();
        int n = strs.length;
        int[] arr = new int[n];
        Map<String, Integer> map = new HashMap<>();

        for(int i = 0 ; i < n; i++){


            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);
            String str = new String(ch);

            if(map.containsKey(str)){
                list.get(map.get(str)).add(strs[i]);
            }else{
                List<String> li = new ArrayList<>();
                li.add(strs[i]);
                list.add(li);
                map.put(str , list.size()-1);
            }
        }

        return list;
    }
}