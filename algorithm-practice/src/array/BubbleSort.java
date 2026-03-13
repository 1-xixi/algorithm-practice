package array;
/*冒泡排序*/
import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {

        int[] arr = {5, 3, 8, 2, 6};

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }

            }

        }
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
//第一个 for = 比较轮数
//第二个 for = 哪两个比较
//一轮一轮比较相邻元素
//每一轮把最大值推到最后