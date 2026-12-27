/*
 * Convert an m-ary tree (MTreeNode) to its binary left-child / right-sibling representation (BinaryNode).
 *
 * Algorithm (recursive):
 * - For an m-ary node N:
 *   - Create BinaryNode b = new BinaryNode(N.value)
 *   - If N has children:
 *       b.left = convert(children.get(0))
 *       then chain converted children with .right pointers:
 *         convert(children.get(0)).right = convert(children.get(1)) ...
 *
 * This produces the classic left-child right-sibling binary encoding.
*/

public class TreeConverter {

    public static BinaryNode convert(MTreeNode root) {
        if (root == null) return null;

        BinaryNode bRoot = new BinaryNode(root.value);

        if (root.children != null && !root.children.isEmpty()) {
            // convert first child and attach as left
            BinaryNode first = convert(root.children.get(0));
            bRoot.left = first;

            // for remaining children, convert and chain as right sibling
            BinaryNode prev = first;
            for (int i = 1; i < root.children.size(); i++) {
                BinaryNode cur = convert(root.children.get(i));
                prev.right = cur;
                prev = cur;
            }
        }

        return bRoot;
    }
}