package tree.ds.task;

public class MainTreeE {
    public static void main(String[] args) {
        TreeNode<String> root = new TreeNode<>("Root");
        TreeNode<String> nodeA = new TreeNode<>("A");
        TreeNode<String> nodeB = new TreeNode<>("B");
        TreeNode<String> leafC = new TreeNode<>("C(Leaf)");
        TreeNode<String> leafD = new TreeNode<>("D(Leaf)");

        root.addChild(nodeA);
        root.addChild(nodeB);
        nodeA.addChild(leafC);
        nodeB.addChild(leafD);

        TreeE<String> treeE = new TreeE<>(root);

        System.out.println("--- Hasil Eksekusi Soal E ---");
        treeE.printLeaves(); 
        // Output: C(Leaf) D(Leaf)
    }
}