import java.util.*;

public class LowestCommonAncesterInBST {
  static class TreeNode {
    int val;
    TreeNode left , right;
    public TreeNode(int val) {
      this.val = val;
    }
  }

  // Create BST
  public static TreeNode insert(TreeNode root, int val) {
    if(root == null) return new TreeNode(val);
    if(root.val > val) {
      root.left = insert(root.left, val);
    } else {
      root.right = insert(root.right, val);
    }
    return root;
  }

  //solve
  public static int solve(TreeNode root, int p, int q) {
    while(root != null){
      int val = root.val;
      if(val < p && val < q) {
        root = root.right;
      } else if(val > p && val > q) {
        root = root.left;
      } else return val;
    }
    return -1;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    TreeNode root = null;
    for(int i = 0 ; i < n ; i++) {
      int val = sc.nextInt();
      root = insert(root, val);
    }
    int p, q;
    p = sc.nextInt();
    q = sc.nextInt();
    System.out.println(solve(root, p, q));
  }
}
