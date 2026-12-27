import java.io.FileWriter;
import java.io.IOException;
import java.util.IdentityHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class TreeVisualizer {

    /*
     * Generate a single DOT file with two clusters:
     * 1. Original m-ary tree
     * 2. Converted binary tree
     *
     * They will appear side-by-side in the Graphviz layout.
    */

    public static void generateSideBySide(MTreeNode mRoot, BinaryNode bRoot, String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {

            writer.write("digraph TreeComparison {\n");
            writer.write("  rankdir=LR;\n"); // left-to-right layout
            writer.write("  node [shape=circle, fontname=\"Arial\"];\n");

            // M-ary tree cluster
            writer.write("  subgraph cluster_m {\n");
            writer.write("    label=\"M-ary Tree\";\n");
            writer.write("    style=rounded;\n");

            IdentityHashMap<MTreeNode, String> mIds = new IdentityHashMap<>();
            AtomicInteger mCounter = new AtomicInteger(0);
            assignIdsM(mRoot, mIds, mCounter);
            writeMNodesAndEdges(mRoot, mIds, writer);

            writer.write("  }\n");

            // Binary tree cluster
            writer.write("  subgraph cluster_b {\n");
            writer.write("    label=\"Binary Tree (Left-Child Right-Sibling)\";\n");
            writer.write("    style=rounded;\n");

            IdentityHashMap<BinaryNode, String> bIds = new IdentityHashMap<>();
            AtomicInteger bCounter = new AtomicInteger(0);
            assignIdsB(bRoot, bIds, bCounter);
            writeBNodesAndEdges(bRoot, bIds, writer);

            writer.write("  }\n");

            writer.write("}\n");
        }
    }

    // --- M-ary tree helpers ---
    private static void assignIdsM(MTreeNode node, IdentityHashMap<MTreeNode, String> ids, AtomicInteger counter) {
        if (node == null || ids.containsKey(node)) return;
        ids.put(node, "m" + counter.getAndIncrement());
        if (node.children != null)
            for (MTreeNode c : node.children) assignIdsM(c, ids, counter);
    }

    private static void writeMNodesAndEdges(MTreeNode node, IdentityHashMap<MTreeNode, String> ids, FileWriter writer) throws IOException {
        if (node == null) return;
        String id = ids.get(node);
        writer.write(String.format("    %s [label=\"%s\"];\n", id, escapeLabel(node.value)));

        if (node.children != null) {
            for (int i = 0; i < node.children.size(); i++) {
                MTreeNode c = node.children.get(i);
                String cid = ids.get(c);
                writer.write(String.format("    %s -> %s;\n", id, cid));
                writeMNodesAndEdges(c, ids, writer);
            }
        }
    }

    // --- Binary tree helpers ---
    private static void assignIdsB(BinaryNode node, IdentityHashMap<BinaryNode, String> ids, AtomicInteger counter) {
        if (node == null || ids.containsKey(node)) return;
        ids.put(node, "b" + counter.getAndIncrement());
        assignIdsB(node.left, ids, counter);
        assignIdsB(node.right, ids, counter);
    }

    private static void writeBNodesAndEdges(BinaryNode node, IdentityHashMap<BinaryNode, String> ids, FileWriter writer) throws IOException {
        if (node == null) return;
        String id = ids.get(node);
        writer.write(String.format("    %s [label=\"%s\"];\n", id, escapeLabel(node.value)));

        if (node.left != null) {
            writer.write(String.format("    %s -> %s [label=\"L\"];\n", id, ids.get(node.left)));
            writeBNodesAndEdges(node.left, ids, writer);
        }
        if (node.right != null) {
            writer.write(String.format("    %s -> %s [label=\"R\"];\n", id, ids.get(node.right)));
            writeBNodesAndEdges(node.right, ids, writer);
        }
    }

    // Basic DOT escaping
    private static String escapeLabel(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    // Try rendering DOT -> PNG
    public static boolean renderDotToPng(String dotFile, String pngFile) {
        try {
            ProcessBuilder pb = new ProcessBuilder("dot", "-Tpng", dotFile, "-o", pngFile);
            pb.redirectErrorStream(true);
            Process p = pb.start();
            int exit = p.waitFor();
            return exit == 0;
        } catch (Exception e) {
            return false;
        }
    }
}