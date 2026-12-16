class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> mp = new HashMap<>();

        HashSet<Integer> st = new HashSet<>();

        for(int i : arr){
            mp.put(i,mp.getOrDefault(i,0)+1);
        }

        for(int freq : mp.values()){
            if(!st.add(freq)) return false;
        }
    
    return true;
    
    
    }

}