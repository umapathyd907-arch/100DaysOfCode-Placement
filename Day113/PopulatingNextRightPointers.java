// LeetCode #116 - Populating Next Right Pointers in Each Node
// https://leetcode.com/problems/populating-next-right-pointers-in-each-node/

class Solution {
    public Node connect(Node root) {
        Node leftmost = root;

        while (leftmost != null && leftmost.left != null) {
            Node curr = leftmost;

            while (curr != null) {
                curr.left.next = curr.right;

                if (curr.next != null) {
                    curr.right.next = curr.next.left;
                }

                curr = curr.next;
            }

            leftmost = leftmost.left;
        }

        return root;
    }
}
