public class Node<T> {
    T data;
    Node<T> next;
    int index;        // this node's position in the list (0, 1, 2, ...)

    Node(T data, int index, Node <T> next) {
        this.data = data;
        this.index = index;
        this.next = next;
    }
}