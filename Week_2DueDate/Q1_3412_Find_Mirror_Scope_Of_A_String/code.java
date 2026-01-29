package Q1_3412_Find_Mirror_Scope_Of_A_String;

import java.util.ArrayDeque;

public class code {
    public long calculateScore(String s) {
        int n = s.length();
        ArrayDeque<Integer>[] st = new ArrayDeque[26];
        for (int i = 0; i < 26; i++) st[i] = new ArrayDeque<>();

        long score = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            int m = 25 - c;
            if (!st[m].isEmpty()) {
                int j = st[m].removeLast();
                score += (long)(i - j);
            } else {
                st[c].addLast(i);
            }
        }
        return score;
    }
}
