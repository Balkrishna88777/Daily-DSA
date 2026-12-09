class Solution {
    public boolean matchReplacement(String s, String sub,
                                    char[][] mappings) {

        HashMap<Character, HashSet<Character>> map =
            new HashMap<>();

        for (char[] pair : mappings) {
            map.computeIfAbsent(pair[0], x -> new HashSet<>())
               .add(pair[1]);
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {

            int j = 0;

            while (j < m) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a == b ||
                    (map.containsKey(a) &&
                     map.get(a).contains(b))) {
                    j++;
                } else {
                    break;
                }
            }

            if (j == m) return true;
        }

        return false;
    }
}