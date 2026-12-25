class Solution {
    public int flipLights(int n, int m) {
        n = Math.min(n, 3);
        m = Math.min(m, 3);
        int mask = (1 << n) - 1;
        int[] buttons = {mask, 0, 0, 0};
        for (int i = 0; i < n; i++) {
            if ((i + 1) % 2 == 0)
                buttons[1] |= (1 << i);
            else
               buttons[2] |= (1 << i);
            if (i % 3 == 0)
                buttons[3] |= (1 << i);
        }
        Set<Integer> states = new HashSet<>();
        states.add(mask);
        for (int i = 0; i < m; i++) {
            Set<Integer> next = new HashSet<>();
            for (int state : states) {
                for (int button : buttons) {
                    next.add(state ^ button);
                }
            }
            states = next;
        }
        return states.size();
    }
}