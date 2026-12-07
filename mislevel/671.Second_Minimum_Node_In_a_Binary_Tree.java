class Solution {
    List<Integer>list=new ArrayList<>();
    public void trav(TreeNode root)
    {
        if(root==null)
        {
            return;
        }
        if(!list.contains(root.val))
        {
            list.add(root.val);
        }
        trav(root.left);
        trav(root.right);
    }
    public int findSecondMinimumValue(TreeNode root) {
        trav(root);
        Collections.sort(list);
        if(list.size()<2)
        {
            return -1;
        }
        return list.get(1);
    }
}
