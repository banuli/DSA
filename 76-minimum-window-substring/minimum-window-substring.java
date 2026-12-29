class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int m = t.length();
        int count = m;

        HashMap<Character,Integer> hm = new HashMap<>();
        
        // have a target charcaters in a hashmap
        for(int i=0;i<m;i++){
            char ch = t.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }

        // use 2 pointer and get the lengths
        int start=0;
        int end = 0;
        int minlen = Integer.MAX_VALUE;
        int left = 0;
        for(int right = 0 ; right < n ; right++){
            char ch1 = s.charAt(right);

            if(hm.containsKey(ch1)){
                if(hm.get(ch1) > 0){
                    count--;
                }
                hm.put(ch1,hm.getOrDefault(ch1,0)-1);
            }

            while(count ==0){
                if(minlen > (right-left+1)){
                    minlen = (right-left+1);
                    start = left;
                    end = right+1;
                }
                char ch2 = s.charAt(left);
                if(hm.containsKey(ch2)){
                    hm.put(ch2,hm.getOrDefault(ch2,0)+1);
                    if(hm.get(ch2) > 0){
                        count++;
                    }
                }
                left++;
            }
        }

        if(minlen == Integer.MAX_VALUE) return "";

        return s.substring(start,end);
        
    }
}