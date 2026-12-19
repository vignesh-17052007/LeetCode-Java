class Solution {
    public boolean isValid(String s) {

        int top = -1;
        int value = s.length();
        char[] arr = new char[value];
        for (int i = 0; i < value; i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                top++;
                arr[top] = ch;
            } 
            else {
                if (top == -1) {
                    return false;
                }
                if (ch == ')' && arr[top] == '(' ||
                    ch == '}' && arr[top] == '{' ||
                    ch == ']' && arr[top] == '[') {

                    top--;
                } 
                else {
                    return false;
                }
            }
        }
        return top == -1;
    }
}