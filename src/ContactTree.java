public class ContactTree {
    private TreeNode root;
    private int size;
    private int inspectedCount;

    public boolean insert(Contact contact) {
        if (contact == null) throw new IllegalArgumentException("Kişi boş olamaz.");
        int oldSize = size;
        root = insert(root, contact);
        return size != oldSize;
    }
    private TreeNode insert(TreeNode node, Contact contact) {
        if (node == null) {
            size++;
            return new TreeNode(contact);
        }
        int comparison = contact.getName().compareTo(node.contact.getName());
        if (comparison < 0) node.left = insert(node.left, contact);
        else if (comparison > 0) node.right = insert(node.right, contact);
        return node;
    }
    public Contact find(String name) {
        inspectedCount = 0;
        Contact result = find(root, name);
        System.out.println("Arama " + name + ": bakılan düğüm=" + inspectedCount);
        return result;
    }
    private Contact find(TreeNode node, String name) {
        if (node == null) return null;
        inspectedCount++;
        int comparison = name.compareTo(node.contact.getName());
        if (comparison == 0) return node.contact;
        return comparison < 0 ? find(node.left, name) : find(node.right, name);
    }
    public boolean delete(String name) {
        int oldSize = size;
        root = delete(root, name);
        return size != oldSize;
    }
    private TreeNode delete(TreeNode node, String name) {
        if (node == null) return null;
        int comparison = name.compareTo(node.contact.getName());
        if (comparison < 0) node.left = delete(node.left, name);
        else if (comparison > 0) node.right = delete(node.right, name);
        else {
            size--;
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            TreeNode successor = minimum(node.right);
            node.contact = successor.contact;
            node.right = removeMinimum(node.right);
        }
        return node;
    }
    private TreeNode minimum(TreeNode node) {
        return node.left == null ? node : minimum(node.left);
    }
    // İki çocuklu silmede sayaç zaten bir azaltıldı.
    private TreeNode removeMinimum(TreeNode node) {
        if (node.left == null) return node.right;
        node.left = removeMinimum(node.left);
        return node;
    }
    public void printInOrder() { printInOrder(root); }
    private void printInOrder(TreeNode node) {
        if (node == null) return;
        printInOrder(node.left);
        System.out.println(node.contact);
        printInOrder(node.right);
    }
    public void printPreOrder() { printPreOrder(root); }
    private void printPreOrder(TreeNode node) {
        if (node == null) return;
        System.out.println(node.contact);
        printPreOrder(node.left);
        printPreOrder(node.right);
    }
    public int size() { return size; }
    public int height() { return height(root); }
    private int height(TreeNode node) {
        if (node == null) return -1;
        return 1 + Math.max(height(node.left), height(node.right));
    }
    public void printByPrefix(String prefix) { printByPrefix(root, prefix); }
    private void printByPrefix(TreeNode node, String prefix) {
        if (node == null) return;
        printByPrefix(node.left, prefix);
        if (node.contact.getName().startsWith(prefix)) System.out.println(node.contact);
        printByPrefix(node.right, prefix);
    }
}
