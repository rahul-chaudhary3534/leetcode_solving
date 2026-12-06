
class Solution {

    HashSet<String> set;
    HashMap<Integer, List<String>> memo;

    public List<String> wordBreak(String s, List<String> wordDict) {

        set = new HashSet<>(wordDict);
        memo = new HashMap<>();

        return solve(s, 0);
    }

    private List<String> solve(String s, int start) {

        // Already calculated
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> result = new ArrayList<>();

        // Entire string is processed
        if (start == s.length()) {
            result.add("");
            return result;
        }

        // Try every possible ending index
        for (int end = start + 1; end <= s.length(); end++) {

            String word = s.substring(start, end);

            if (set.contains(word)) {

                List<String> remaining = solve(s, end);

                for (String sentence : remaining) {

                    if (sentence.isEmpty()) {
                        result.add(word);
                    } else {
                        result.add(word + " " + sentence);
                    }
                }
            }
        }

        memo.put(start, result);

        return result;
    }
}
