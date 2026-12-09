import org.junit.jupiter.api.Test;
import java.util.Arrays;

class MainTest {

    @Test
    void mergeTest() {

        Integer[] arr = {38, 27, 43, 3, 9, 82, 10};
        Node<Integer> node = new Node<>(38, 7,
                new Node<>(27, 6,
                        new Node<>(43, 5,
                                new Node<>(3, 4,
                                        new Node<>(9, 3,
                                                new Node<>(82, 2,
                                                        new Node<>(10, 1, null)))))));

        Integer[] arrResult = ArrayMergeSort.mergeSort(arr, arr.length);
        System.out.println("Array: " + Arrays.toString(arrResult));

        Node<Integer> nodeResult = LLMergeSort.mergeSort(node, 7);
        System.out.print("LL:    ");
        for (Node<Integer> t = nodeResult; t != null; t = t.next) {
            System.out.print(t.data + " ");
        }
        System.out.println();
    }
}