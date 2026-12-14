class Solution {
    public boolean isValid(String s) {

        Stack<Character> st = new Stack<>(); // Stack of Characters

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[')
                st.push(s.charAt(i));

            else {
                if (st.isEmpty())
                    return false; // EDGE CASE: if the stack is Empty

                char ch = st.peek(); // '('
                if (s.charAt(i) == ')' && ch == '(')
                    st.pop();

                else if (s.charAt(i) == '}' && ch == '{')
                    st.pop();

                else if (s.charAt(i) == ']' && ch == '[')
                    st.pop();

                else
                    return false; // If brackets are MISMATCHED
            }
        }
        return st.isEmpty(); // If String Consists of Completely Open Brackets.
    }
}