class Solution {

    TrieNode root;

    public List<String> findWords(char[][] board, String[] words) {
        int m = board.length;
        int n = board[0].length;
        this.root = new TrieNode();
        for(String word:words){
            addWord(word);
        }
        Set<String> res = new HashSet<>();
        boolean visit[][] = new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!visit[i][j]) dfs(i, j, board, visit, this.root, res, new StringBuilder());
            }
        }
        return res.stream().collect(Collectors.toList());
    }

    private void dfs(int r, int c, char board[][], boolean[][] visit, TrieNode node, Set<String> res, StringBuilder sb){
        if(node.endOfWord) {
            res.add(sb.toString());
        }
        if(r<0||c<0||r==board.length||c==board[0].length||visit[r][c]||node.child[board[r][c] - 'a']==null) return;
        visit[r][c] = true;
        sb.append(board[r][c]);
        node = node.child[board[r][c] - 'a'];
        dfs(r+1, c, board, visit, node, res, sb);
        dfs(r-1, c, board, visit, node, res, sb);
        dfs(r, c+1, board, visit, node, res, sb);
        dfs(r, c-1, board, visit, node, res, sb);
        sb.deleteCharAt(sb.length()-1);
        visit[r][c] = false;
    }

    private void addWord(String word){
        TrieNode cur = root;
        for(char c: word.toCharArray()){
            if(cur.child[c - 'a']==null) cur.child[c - 'a'] = new TrieNode();
            cur = cur.child[c - 'a'];
        }
        cur.endOfWord = true;
    }
}

class TrieNode {
    boolean endOfWord;
    TrieNode[] child = new TrieNode[26];
}
