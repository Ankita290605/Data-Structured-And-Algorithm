class Solution {
    public void dfs(int i, List<List<Integer>> adj, 
                    boolean[] vis, List<Integer> idx){
        vis[i] = true;
        idx.add(i);

        for(int j : adj.get(i)){
            if(!vis[j]){
                dfs(j, adj, vis, idx);
            }
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(List<Integer> p : pairs){
            int u = p.get(0);
            int v = p.get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] vis = new boolean[n];
        char[] arr = s.toCharArray();

        for(int i = 0; i < n; i++){
            if(!vis[i]){
                List<Integer> idx = new ArrayList<>();
                List<Character> ch = new ArrayList<>();

                dfs(i, adj, vis, idx);

                for(int j : idx){
                    ch.add(arr[j]);
                }

                Collections.sort(idx);
                Collections.sort(ch);

                for(int j = 0; j < idx.size(); j++){
                    arr[idx.get(j)] = ch.get(j);
                }
            }
        }

        return new String(arr);
    }
}