package tree.ds.task;

public class MainTreeF {
    public static void main(String[] args) {
        TreeNode<String> root = new TreeNode<>("Root"); // Kedalaman 0
        TreeNode<String> nodeA = new TreeNode<>("A");    // Kedalaman 1
        TreeNode<String> nodeB = new TreeNode<>("B");    // Kedalaman 1
        TreeNode<String> nodeC = new TreeNode<>("C");    // Kedalaman 2

        root.addChild(nodeA);
        root.addChild(nodeB);
        nodeA.addChild(nodeC);

        TreeF<String> treeF = new TreeF<>(root);

        System.out.println("--- Hasil Eksekusi Soal F ---");
        System.out.print("Node di kedalaman 1: ");
        treeF.printAtDepth(1); 
        // Output: A B
    }
}