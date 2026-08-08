class Solution {
    public List<String> letterCombinations(String digits) {

        StringBuilder sb = new StringBuilder(digits);
        Map<Integer, String> map = new HashMap<>();
        List<String> list = new ArrayList<>();
        int n = sb.length();
        String s = "";

        map.put(2, "abc");
        map.put(3, "def");
        map.put(4, "ghi");
        map.put(5, "jkl");
        map.put(6, "mno");
        map.put(7, "pqrs");
        map.put(8, "tuv");
        map.put(9, "wxyz");

        list.add("");

        for(int i=0; i<n; i++){
            s = map.get(sb.charAt(i) - '0');

            List<String> temp = new ArrayList<>();

            for(String str : list ){
                for(char c : s.toCharArray()){
                    temp.add(str + c);
                }
            }

            list = temp;
        }

        return list;
    }
}