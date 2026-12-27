import java.util.ArrayList;
import java.util.List;

/*
 * Simple m-ary tree node.
 * value: any string label (e.g., "A", "42", etc.)
 * children: list of child nodes, in order.
 */

public class MTreeNode {
    public String value;
    public List<MTreeNode> children;

    public MTreeNode(String value) {
        this.value = value;
        this.children = new ArrayList<>();
    }

    public void addChild(MTreeNode child) {
        children.add(child);
    }

    @Override
    public String toString() {
        return value;
    }
    // This means, if someone prints this object, just show its value.
    // So System.out.println(A); will output "A" and nothing ugly like "MTreeNode@1a2b3c"
}