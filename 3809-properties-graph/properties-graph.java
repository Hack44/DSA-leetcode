class Solution {
    public int numberOfComponents(int[][] properties, int k) {
        int n = properties.length;
        HashSet<Integer>[] sets = new HashSet[n];
        for (int i = 0; i < n; i++){
            sets[i] = new HashSet<>();
            for (int num : properties[i]){
                sets[i].add(num);
            }
        }
        ArrayList<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++){
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++){
                int count = 0;
                for (int num : sets[i]){
                    if (sets[j].contains(num)){
                        count++;
                    }
                }
                if (count >= k) {
                    adj[i].add(j);
                    adj[j].add(i);
                }
            }
        }
        boolean[] visited = new boolean[n];
        int components = 0;
        for (int i = 0; i < n; i++){
            if (!visited[i]){
                components++;
                dfs(i, adj, visited);
            }
        }
        return components;
    }
    public void dfs(int node, ArrayList<Integer>[] adj,boolean[] visited){
        visited[node] = true;
        for (int neighbour : adj[node]){
            if (!visited[neighbour]){
                dfs(neighbour, adj, visited);
            }
        }
    }
}
