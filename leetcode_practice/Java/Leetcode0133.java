/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    boolean[] seen;
    Map<Integer, Node> map;
    public Node cloneGraph(Node node) {
        if(node==null){
            return null;
        }
        seen = new boolean[102];
        map = new HashMap<>();
        bfs(node);
        return map.get(node.val);
    }
    
    public void bfs(Node root){
        if(seen[root.val]){
            return;}
        else{
            Node node = new Node(root.val, new ArrayList<>());
            map.put(root.val, node);
            seen[node.val]=true;
            for(Node n: root.neighbors){
                bfs(n);
                node.neighbors.add(map.get(n.val));
            }
        }
    }
}