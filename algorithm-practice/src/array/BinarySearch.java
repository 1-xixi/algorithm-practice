package array;

public class BinarySearch {
    /*
 二分查找法，查找指定元素
*/
    public static void main(String[] args) {

        int[] arr = {-45,-35,-20 ,-10,1,20,23,34,45,50,56};
        //需要查找的元素
        int a = -45;
        //表示几个位置 (开始位置、结束位置、中间位置)
        int start = 0;
        int end = arr.length - 1;

        boolean flag = false;  // 标记是否找到

        while(start <= end) {
            int middle = (start + end) / 2;

            //比对规则
            if (a > arr[middle]) {
                //查找元素在右边
                start = middle + 1;

            } else if (a < arr[middle]) {
                //查找元素在左边
                end  = middle - 1;

            } else {
                //找到该元素
                System.out.println("middle="+middle);
                flag = true;
                break;
            }
        }

        //如果没找到
        if(!flag){
            System.out.println("没有找到该元素");
        }
    }
}
