class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character,Integer> h1 = new HashMap<>();
        HashMap<Character,Integer> h2 = new HashMap<>();
        for (int i=0; i<s.length();i++){
            int cnt1=h1.get(s.charAt(i)) == null? 0:h1.get(s.charAt(i));
            h1.put(s.charAt(i),cnt1+=1);
            int cnt2=h2.get(t.charAt(i)) == null? 0:h2.get(t.charAt(i));
            h2.put(t.charAt(i),cnt2+=1);
        }
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!(h1.get(ch).equals(h2.get(ch)))){
                return false;
            }
        }

        return true;
    }
}
