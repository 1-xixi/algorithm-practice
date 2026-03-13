package array;

import java.util.Arrays;

public class arraybasic {
    public static void main(String[] args) {
        //    一维数组有2种创建方式：1 长度 2.个数（可简写）
        int [] intAry = new int [10];
        int [] intAry2 = new int[]{1,2,3,4,5,6,7,8,9,10};
        int [] intAry3 = {1,2,3,4,5,6,7,8,9,10};//简写
        // 二维数组有两种创建方式
        int [][] ary = {{1,2},{3,4},{5,6}};
        int[][] ary1 = new int[10][10];
//        数组元素个数 = arr.length
//最大下标 = arr.length - 1
        System.out.println(intAry.length);
        for (int i = 0; i < intAry2.length; i++) {
            System.out.println(intAry2[i]);
        }

    }

}
/*数组采用一段连续的存储单元来存储数据
特点：指定下标查找快O(1),插入删除O(N) 查询快插入慢
结构就是：
index   value
0  →   18
1  →   20
* */
