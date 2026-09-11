package trees.binaryTrees;

import java.util.HashMap;

public class BinaryTreeFromInorderAndPreorder {
    
    HashMap<Integer, Integer> inorderIndex = new HashMap<>();
    int preorderIndex = 0;

    public TreeNode buildTree(int[] A, int[] B) {

        // Store index of every element in inorder
        for (int i = 0; i < B.length; i++) {
            inorderIndex.put(B[i], i);
        }

        return build(A, 0, B.length - 1);
    }

    private TreeNode build(int[] preorder, int left, int right) {

        // No elements in this subtree
        if (left > right) {
            return null;
        }

        // First preorder element is the root
        int rootValue = preorder[preorderIndex++];

        TreeNode root = new TreeNode(rootValue);

        // Find root position in inorder
        int rootIndex = inorderIndex.get(rootValue);

        // Build left subtree
        root.left = build(preorder, left, rootIndex - 1);

        // Build right subtree
        root.right = build(preorder, rootIndex + 1, right);

        return root;
    }
}
