class Solution {
    public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) return new ArrayList<>();
        List<String> map =
            List.of("", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz");
        List<String> res = new ArrayList<>();
        dfs(0, new StringBuilder(), digits, map, res);
        return res;
    }

    private void dfs(int idx, StringBuilder sb, String digits, List<String> map, List<String> res) {
        if (idx >= digits.length()) {
            res.add(sb.toString());
            return;
        }
        String letters = map.get(digits.charAt(idx)-'0');
        for (char ch : letters.toCharArray()) {
            sb.append(ch);
            dfs(idx+1, sb, digits, map, res);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
