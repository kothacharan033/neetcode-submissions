class Solution {
    public boolean isValid(String s) {
        Stack<Character> stk = new Stack<>();
        Map<Character, Character> map = new HashMap<>();
        map.put(')','(');
        map.put(']','[');
        map.put('}','{');
        for(char ch: s.toCharArray()) {
            if(ch == '(' || ch == '{' || ch == '[') {
                stk.push(ch);
            } else if(!stk.isEmpty() && stk.peek() == map.get(ch)) {
                stk.pop();
            } else {
                return false;
            }
        }
        return stk.size() == 0;
    }
}
