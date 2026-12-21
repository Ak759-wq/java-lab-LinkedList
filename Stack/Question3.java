class Question3 {

    boolean isOpening(char ch) {
        return ch == '{' || ch == '(' || ch == '[';
    }

    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (isOpening(ch)) {
                st.push(ch);
            } else {
               
                if (st.empty()) {
                    return false;
                }

                char peek = st.peek();

                if ((peek == '(' && ch == ')') ||
                    (peek == '{' && ch == '}') ||
                    (peek == '[' && ch == ']')) {
                    st.pop();
                } else {
                    return false;
                }
            }
        }

        return st.empty();
    }
}