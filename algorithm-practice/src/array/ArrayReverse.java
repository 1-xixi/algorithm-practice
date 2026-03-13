package array;
/*数组反转*/
public class ArrayReverse {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        for (int i = 0; i < arr.length / 2; i++) {

            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;

        }


        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

/*
1 从数组两端开始
2 把两端的元素交换
3 不断向中间移动
* */

/*其他版本
  public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        int i = 0;

        while (i < arr.length / 2) {

            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;

            i++;
        }

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
* */