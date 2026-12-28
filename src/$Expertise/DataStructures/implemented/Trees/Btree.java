package $Expertise.DataStructures.implemented.Trees;

import java.util.*;

//{-----DFS TRAVERSAL----}
//Inorder-Left Node Right
//PreOrder-Node Left Right
//Post Order-Left Right Node

//{-------BFS-----}
//Just go at each level.
class Node{
    int data;
    Node right;
    Node left;

    public Node(int data) {
        this.data = data;
        right= null;
        left=null;
    }
}
/*
            0
            /\
           1  2
         / \   /    \
         3 4   5       6
        /\ /\   /  \   /\
       7 8 9,10 11,12,13,14
      /\
     15 16
 */
class FixedTree{
    Node node;

      FixedTree(){
         //0
        this.node= new Node(0);
        node.right= new Node(2);
        node.left= new Node(1);

      //2
         node.right.right= new Node(6);
         node.right.left= new Node(5);
      //6
         node.right.right.right= new Node(14);
         node.right.right.left= new Node(13);
         //5
         node.right.left.right= new Node(12);
         node.right.left.left= new Node(11);
         //1
         node.left.right= new Node(4);
         node.left.left= new Node(3);
         //3
         node.left.left.left= new Node(7);
         node.left.left.right= new Node(8);
         //7
          node.left.left.left.left= new Node(15);
          node.left.left.left.right= new Node(16);
         //4
         node.left.right.right= new Node(10);
         node.left.right.left= new Node(9);

    }
    public Node getNode(){
        return this.node;
    }
    /**
     *<h1>DFS TRAVERSAL</h1>
     * <li>Inorder- left node right from bottom</li>
     */
    void inOrderTraversal(Node node){
        if (node== null)
            return;
        inOrderTraversal(node.left);
        System.out.println(node.data);
        inOrderTraversal(node.right);
    }

    /**
     * Pre-Order--> Root left right
     */
    void preOrderTraversal(Node node){
        if (node == null)
            return;
        System.out.println(node.data);
        preOrderTraversal(node.left);
        preOrderTraversal(node.right);
    }
    /**
     * Post orer- > left right node
     */
    void postOrderTraversal(Node node){
        if (node== null)
            return;
        postOrderTraversal(node.left);
        postOrderTraversal(node.right);
    }

    /**
     * <h1>BFS of tree - Level Order</h1>
     */
    void levelOrderTraversalOfTress(Node node){

        List<List<Integer>> wrapList= new ArrayList<>();
        Queue<Node> nodeQueue= new LinkedList<>();
        if (node== null)
        {
            System.out.println("Empty Tree");
            System.exit(-1);
        }
        nodeQueue.offer(node);
        while (!nodeQueue.isEmpty()){
            int level = nodeQueue.size();
            List<Integer> sublist= new ArrayList<>();

            for (int i = 0; i < level; i++) {
                if (nodeQueue.peek().left!=null)
                    nodeQueue.offer(nodeQueue.peek().left);
                if (nodeQueue.peek().right!=null)
                    nodeQueue.offer(nodeQueue.peek().right);
                sublist.add(nodeQueue.poll().data);
            }

            wrapList.add(sublist);
        }

        System.out.println(wrapList);
    }

    /**
     *Max depth of a tree
     * <li>Follows a recursive approach to find right end and left end</li>
     * <li>Add 1 to the max while calling each side</li>
     */

    int maxDepthOfTree(Node node){
        if (node==null)
            return 0;
        int lh= maxDepthOfTree(node.left);
        int ri= maxDepthOfTree(node.right);

        return 1+Math.max(lh,ri);
    }

    int findHeightTillNode(Node node){
        if (node==null)
            return  0;
        int lh = findHeightTillNode(node.left);
        if (lh==-1)
            return -1;
        int rh = findHeightTillNode(node.right);
        if (rh==-1)
            return -1;
        if (Math.abs(lh-rh)>-1)
            return -1;
        return Math.max(lh,rh)+1;
    }

    int findDiameterHeight(Node node,int[] dia ){
        if ( node==null)
            return 0;
        int lh= findDiameterHeight(node.left,dia);
        int rh= findDiameterHeight(node.right,dia);

        dia[0]=Math.max(dia[0],rh+lh);
        return 1+ Math.max(lh,rh);
    }
    /**
     *finds if tree is balanced using finding height using above function
     * if the left height > right height diff than 1 the tree is not balanced
     */
    boolean findIfTheTreeIsBalanced(Node node){
       return findHeightTillNode(node)!=-1;
    }

    /**
     *<h1> Find the diameter of a tree</h1>
     */
    int findDiameterOfATree(Node node){
        int[] dia= new int[1];
        findDiameterHeight(node,dia);
        return dia[0];
    }

    /**
     *<h1>Return the Max sum from each path</h1>
     */
    int maxPathDown(Node node, int[] arr){
        if ( node==null)
            return 0;
        int lh= Math.max(0,maxPathDown(node.left,arr));
        int rh= Math.max(0,maxPathDown(node.right,arr));
        arr[0]=Math.max(arr[0],lh+rh+node.data);
        return Math.max(lh,rh)+node.data;
    }

    boolean isTreeSymmetrical(Node left, Node right){
        if (left==null || right == null)
            return false;
        if (left.data!=right.data)
            return false;
        return isTreeSymmetrical(left.left,right.left) &&
                isTreeSymmetrical(left.right,right.right);
    }

    /**
     *<h1>Find the lowest common ancestor between two give nodes</h1>
     */
    Node lowestCommonAncestor(Node curr, Node one, Node two){
        if (curr == null|| one == null || two== null)
            return curr;
        Node left = lowestCommonAncestor(curr.left,one,two);
        Node right = lowestCommonAncestor(curr.right,one,two);
        if (left==null)
            return right;
        else if(right==null)
            return left;
        else
            return curr;
    }


}




public class Btree {
    public static void main(String[] args) {
     FixedTree fixedTree = new FixedTree();
     fixedTree.inOrderTraversal(fixedTree.getNode());
    }
}
