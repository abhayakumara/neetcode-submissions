class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if(!wordSet.contains(endWord)) {
            return 0;
        }

        Deque<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        // wordSet.remove(beginWord);
        int ans = 1;

        while(!q.isEmpty()) {
            int size = q.size();

            for(int i=0; i<size; i++) {
                String polled = q.poll();
                if(polled.equals(endWord)) {
                    return ans;
                }

                char[] arr = polled.toCharArray();
                for(int j=0; j<arr.length; j++) {
                    for(char ch='a'; ch<='z'; ch++) {
                        char original = arr[j];
                        arr[j] = ch;
                        String newWord = new String(arr);

                        if(wordSet.contains(newWord)) {
                            wordSet.remove(newWord);
                            q.offer(newWord);
                        }
                        arr[j] = original;
                    }
                }
            }
            ans++;
        }
        return 0;
    }
}
