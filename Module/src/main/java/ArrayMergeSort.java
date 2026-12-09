import java.util.Arrays;

public class ArrayMergeSort {
    static <T extends Comparable<T>> T[] merge(T[] left, T[] right, T[] out) {
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i].compareTo(right[j]) <= 0) {
                out[k] = left[i];
                i++;
            } else {
                out[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < left.length) {
            out[k] = left[i];
            i++;
            k++;
        }

        while (j < right.length) {
            out[k] = right[j];
            j++;
            k++;
        }

        return out;
    }

    public static <T extends Comparable<T>> T[] mergeSort(T[] arr, int size) {
        if (size <= 1) return arr;

        int mid = size / 2;

        T[] leftArr  = Arrays.copyOfRange(arr, 0, mid);
        T[] rightArr = Arrays.copyOfRange(arr, mid, size);

        T[] left  = mergeSort(leftArr, mid);
        T[] right = mergeSort(rightArr, size - mid);

        return merge(left, right, arr);
    }
}
