import java.util.*;

public class Main {

    public static MTreeNode buildTreeFromInput() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter root value: ");
        String rootVal = sc.nextLine();

        MTreeNode root = new MTreeNode(rootVal);
        Queue<MTreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            MTreeNode current = queue.poll();

            System.out.print("Number of children of " + current.value + ": ");
            int numChildren = Integer.parseInt(sc.nextLine());

            for (int i = 1; i <= numChildren; i++) {
                System.out.print("Child " + i + " of " + current.value + ": ");
                String childVal = sc.nextLine();

                MTreeNode child = new MTreeNode(childVal);
                current.addChild(child);
                queue.add(child);
            }
        }

        return root;
    }

    public static void main(String[] args) {

        System.out.println("Build your M-ary Tree");
        MTreeNode mRoot = buildTreeFromInput();

        BinaryNode bRoot = TreeConverter.convert(mRoot);

        String outputDot = "comparisonTree.dot";
        try {
            TreeVisualizer.generateSideBySide(mRoot, bRoot, outputDot);
            System.out.println("Generated DOT file: " + outputDot);

        } catch (Exception e) {
            e.printStackTrace();
        }

        String outputPng = "comparisonTree.png";
        boolean rendered = TreeVisualizer.renderDotToPng(outputDot, outputPng);

        if (rendered)
            System.out.println("Rendered PNG: " + outputPng);
        else
            System.out.println("Could not render automatically. Run:\n dot -Tpng " + outputDot + " -o " + outputPng);
    }
}