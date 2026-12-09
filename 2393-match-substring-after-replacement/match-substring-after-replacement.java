class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n=sub.length();
        int m=s.length();
        if(n>m) return false;
        HashMap<Character,HashSet<Character>> map=new HashMap<>();
        for(char[] ch:mappings){
            char old=ch[0];
            char neww=ch[1];
            if(!map.containsKey(old)){
                map.put(old,new HashSet());
            }
            map.get(old).add(neww);
        }
        for (int i = 0; i <= m - n; i++) {
            int j = 0;

            while (j < n) {
                char a = s.charAt(i + j);
                char b = sub.charAt(j);

                if (a == b) {
                    j++;
                }
                else if (map.containsKey(b) && map.get(b).contains(a)) {
                    j++;
                }
                else {
                    break;
                }
            }

            if (j == n) {
                return true;
            }
        }
        return false;
    }
}