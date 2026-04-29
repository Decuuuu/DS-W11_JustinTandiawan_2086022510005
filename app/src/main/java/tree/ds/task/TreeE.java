package tree.ds.task;

public class TreeE<T> {
    private TreeNode<T> root;

    public TreeE(TreeNode<T> root) {
        this.root = root;
    }

    // Hanya berisi logika Soal 4.3e
    public void printLeaves() {
        if (this.root != null) {
            printLeavesHelper(this.root);
        }
    }

    private void printLeavesHelper(TreeNode<T> node) {
        if (node.getChildren().isEmpty()) {
            System.out.print(node.getValue() + " ");
        } else {
            for (TreeNode<T> child : node.getChildren()) {
                printLeavesHelper(child);
            }
        }
    }
}