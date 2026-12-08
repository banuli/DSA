class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        int n = s.length();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(ch =='(' || ch == '{' || ch == '['){
                st.push(ch);
            }else{
                if(st.isEmpty()) return false;
                char checkCh = st.pop();
                if(ch == ')' && checkCh != '(') return false;
                if(ch == ']' && checkCh != '[') return false;
                if(ch == '}' && checkCh != '{') return false;
            }
        }
        if(st.size() > 0) return false;
        return true;

    }
}