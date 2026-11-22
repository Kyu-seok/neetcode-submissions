class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();

        for (String s : operations) {
            if ("+".equals(s)) {
                int a = stack.pop();
                int b = stack.pop();

                stack.push(b);
                stack.push(a);
                stack.push(a + b);
            } else if ("D".equals(s)) {
                int a = stack.pop();
                stack.push(a);
                stack.push(a * 2);
            } else if ("C".equals(s)) {
                stack.pop();
            } else {
                stack.push(Integer.parseInt(s));
            }
        }

        int result = 0;

        while (!stack.isEmpty()) {
            result += stack.pop();
        }

        return result;
    }
}