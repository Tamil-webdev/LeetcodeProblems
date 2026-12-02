class Solution {

    int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        for(int i=0;i<n;i++){
            parent[i] = i;
        }

        for(List<Integer> pair : pairs){
            int a = pair.get(0);
            int b = pair.get(1);

            union(a,b);
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for(int i=0;i<n;i++){
            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        StringBuilder result = new StringBuilder();

        for(int i=0;i<n;i++){
            int root = find(i);
            result.append(map.get(root).poll());
        }

        return result.toString();

    }

    public int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public void union(int a, int b){
        int roota = find(a);
        int rootb = find(b);

        if(roota != rootb){
            parent[roota] = rootb;
        }
    }
}