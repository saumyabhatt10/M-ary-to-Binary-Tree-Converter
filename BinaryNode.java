/**
 * Binary node for left-child / right-sibling representation.
 *
 * left  -> first child
 * right -> next sibling
*/

public class BinaryNode {
    public String value;
    public BinaryNode left;   // first child
    public BinaryNode right;  // next sibling

    public BinaryNode(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }
}