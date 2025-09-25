import java.util.Arrays;

public class MergeSortDemo {

    static int[] L = new int[100], R = new int[100];

    public static void merge(int[] arr, int s, int mid, int e){
        int i1 = 0, i2 = 0, n1 = mid - s + 1, n2 = e - mid, ptr = s;
        for (int i = s; i <= mid; i++) L[i - s] = arr[i];
        for (int i = mid + 1; i <= e; i++) R[i - mid - 1] = arr[i];
        while (i1 < n1 && i2 < n2) {
            if (L[i1] <= R[i2]) {
                arr[ptr++] = L[i1++];
            } else {
                arr[ptr++] = R[i2++];
            }
        }
        while (i1 < n1) {
            arr[ptr++] = L[i1++];
        }
        
        while (i2 < n2) {
            arr[ptr++] = R[i2++];
        }
    }

    public static void mergeSort(int[] arr, int s, int e) {
        if (s >= e) return;
        int mid = (s + e) / 2;
        mergeSort(arr, s, mid);
        mergeSort(arr, mid + 1, e);
        merge(arr, s, mid, e);

    }

    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        mergeSort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }
}
