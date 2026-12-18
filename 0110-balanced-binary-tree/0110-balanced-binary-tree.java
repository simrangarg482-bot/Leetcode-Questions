// space optimization
class Solution {
    public int height(TreeNode root, int [] db) {
        if(root == null) return 0;
        int left = height(root.left, db);
        int right = height(root.right, db);
        int abs = Math.abs(right - left);
        if(abs > 1) db[0] = 1;
        return 1 + Math.max(left, right);
    }
    public boolean isBalanced(TreeNode root) {
        int [] db = new int[1];
        height(root, db);
        if(db[0] == 1) return false;
        return true;
    }
}