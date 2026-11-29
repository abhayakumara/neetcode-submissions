class Solution {
    Map<Character, Set<Character>> adj;
    Map<Character, Boolean> visited;
    StringBuilder ans;
    public String foreignDictionary(String[] words) {
        int n = words.length;
        adj = new HashMap<>();
        // no data in adj
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                adj.putIfAbsent(ch, new HashSet<>());
            }
        }

        //put data by comparing two words side by side first char mismatch is the edge that we need in adj matrix

        for(int i=1; i<n; i++) {
            String w1 = words[i-1], w2 = words[i];
            int minLen = Math.min(w1.length(), w2.length());

            if(w1.length() > w2.length() && w1.substring(0, minLen).equals(w2.substring(0, minLen))) {
                // two words are lexicographically not in sorted order, so we send EMPTY string as output.
                return "";
            }

//put data by comparing two words side by side first char mismatch is the edge that we need in adj matrix
            for(int j=0; j<minLen; j++) {
                if(w1.charAt(j) != w2.charAt(j)) {
                    adj.get(w1.charAt(j)).add(w2.charAt(j));
                    break;
                }
            }
        }

        // now adj matrix is ready to be used in dfs
        visited = new HashMap<>();
        ans = new StringBuilder();

        // for each of the node do a dfs
        for(char c : adj.keySet()) {
            if(dfs(c)) {
                return "";
            }
        }
        return ans.reverse().toString();
    }


    private boolean dfs(char node) {
        if(visited.containsKey(node)) {
            return visited.get(node);
        }

        visited.put(node, true);

        for(char nei : adj.get(node)) {
            if(dfs(nei)) {
                return true;
            }
        }
        visited.put(node, false);
        ans.append(node);
        return false;
    }
}
