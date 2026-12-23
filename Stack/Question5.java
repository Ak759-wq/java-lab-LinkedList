import java.util.*;

class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String op : operations) {
            if (op.equals("C")) {
                stack.removeLast();
            } else if (op.equals("D")) {
                stack.addLast(2 * stack.peekLast());
            } else if (op.equals("+")) {
                int last = stack.removeLast();
                int secondLast = stack.peekLast();
                stack.addLast(last);
                stack.addLast(last + secondLast);
            } else {
                stack.addLast(Integer.parseInt(op));
            }
        }

        int sum = 0;
        for (int score : stack) {
            sum += score;
        }
        return sum;
    }
}