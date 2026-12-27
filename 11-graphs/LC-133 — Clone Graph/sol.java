class Solution {
    Map<Node,Node> vis=new HashMap<>();
    public Node cloneGraph(Node node) {
        if(node==null) return node;
        if(vis.containsKey(node)) return vis.get(node);
        Node clonenode=new Node(node.val,new ArrayList<>());
        vis.put(node,clonenode);
        for(Node nei:node.neighbors){
            clonenode.neighbors.add(cloneGraph(nei)); // Recursion calls
        }
        return clonenode;
    }
}
