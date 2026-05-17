package recursive;

import java.util.ArrayList;
import java.util.List;

class Solution {

    public static void main(String[] args) {
        List<String> ans = Solution.generateParenthesis(4);
        System.out.println(ans);
    }
    public static List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        backtrack(ans,new StringBuilder(""),0,0,n);
        return ans;

    }
    private static void backtrack(List<String> res, StringBuilder current, int open, int close, int max) {
        // Base case: if the current combination is valid
        if (open == max && close == max) {
            res.add(current.toString());
            return;
        }

        // Add an open parenthesis if open < max
        if (open < max) {
            current.append("(");
            backtrack(res, current, open + 1, close, max); // Recur with one more open
            current.deleteCharAt(current.length() - 1); // Backtrack
        }

        // Add a closing parenthesis if close < open
        if (close < open) {
            current.append(")");
            backtrack(res, current, open, close + 1, max); // Recur with one more close
            current.deleteCharAt(current.length() - 1); // Backtrack
        }
    }

}
