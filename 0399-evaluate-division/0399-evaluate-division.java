class Solution {
    Map<String, List<Edge>> graph = new HashMap<>();

    static class Edge {
        String node;
        double weight;
        Edge(String node, double weight) {
            this.node = node;
            this.weight = weight;
        }
    }

    private double dfs(String node, String target, Set<String> visited) {
        if(node.equals(target)) return 1.0;
        visited.add(node);
        for(Edge edge : graph.get(node)){
            if(!visited.contains(edge.node)){
                double result = dfs(edge.node, target, visited);
                if(result != -1.0) return result * edge.weight;
            }
        }
        return -1.0;
    }

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        for(int i=0; i<equations.size(); i++){
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            graph.putIfAbsent(a, new ArrayList<>());
            graph.putIfAbsent(b, new ArrayList<>());
            graph.get(a).add(new Edge(b, values[i]));
            graph.get(b).add(new Edge(a, 1.0 / values[i]));
        }
        double[] res = new double[queries.size()];
        for(int i=0; i<queries.size(); i++){
            String a = queries.get(i).get(0);
            String b = queries.get(i).get(1);
            if(!graph.containsKey(a) || !graph.containsKey(b)){
                res[i] = -1.0;
                continue;
            }
            res[i] = dfs(a, b, new HashSet<>());
        }
        return res;
    }
}
