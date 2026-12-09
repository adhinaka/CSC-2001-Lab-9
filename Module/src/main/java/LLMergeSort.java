public class LLMergeSort {

    public static <T extends Comparable<T>> Node<T> mergeSort(Node<T> root, int size) {

        if (size <= 1) {
            return root;
        }

        int mid = size / 2;
        int leftTailIndex = root.index - (mid - 1);

        Node<T> leftTail = root;
        while (leftTail.index > leftTailIndex) {
            leftTail = leftTail.next;
        }

        Node<T> rightRoot = leftTail.next;
        leftTail.next = null;

        Node<T> left  = mergeSort(root, mid);
        Node<T> right = mergeSort(rightRoot, size - mid);

        return merge(left, right);
    }

    static <T extends Comparable<T>> Node<T> merge(Node<T> left, Node<T> right) {
        Node<T> toSort = new Node<>(null, -1, null);
        Node<T> out = toSort;

        while (left != null && right != null) {
            if (left.data.compareTo(right.data) <= 0) {
                out.next = left;
                left = left.next;
            } else {
                out.next = right;
                right = right.next;
            }
            out = out.next;
        }

        if (left != null) {
            out.next = left;
        } else {
            out.next = right;
        }

        return toSort.next;
    }
}
