package tree.ds.task;

public class TreeF<T> {
    private TreeNode<T> root;

    public TreeF(TreeNode<T> root) {
        this.root = root;
    }

    // Hanya berisi logika Soal 4.3f
    public void printAtDepth(int n) {
        if (this.root != null) {
            printAtDepthHelper(this.root, n, 0); 
        }
    }

    private void printAtDepthHelper(TreeNode<T> node, int targetDepth, int currentDepth) {
        if (currentDepth == targetDepth) {
            System.out.print(node.getValue() + " ");
            return;
        }

        for (TreeNode<T> child : node.getChildren()) {
            printAtDepthHelper(child, targetDepth, currentDepth + 1);
        }
    }
}