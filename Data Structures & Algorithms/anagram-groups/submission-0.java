class Solution {
    public String getArrFromString(String str){
        int[] arr = new int[26];
        for(int i=0;i<str.length();i++){
            int cha = str.charAt(i);
            arr[cha-97]+=1;
        }
        return Arrays.toString(arr);
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hashMap=new HashMap();
        for(int i=0;i<strs.length;i++){
            hashMap.computeIfAbsent(getArrFromString(strs[i]),key -> new ArrayList<>()).add(strs[i]);
        }
            return new ArrayList<>(hashMap.values());
    }
}
