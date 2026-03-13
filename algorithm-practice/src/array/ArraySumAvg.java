package array;
/*数组的和，平均值*/
public class ArraySumAvg {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int sum = 0; // 用来存总和

        // 遍历数组求和
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        // 计算平均值
        double avg = (double) sum / arr.length;

        System.out.println("数组总和：" + sum);
        System.out.println("平均值：" + avg);
    }
}
