package hashmap;

public class HashIndexDemo {
    public static void main(String[] args) {
//put方法，hashmap在存储数据时，会把key和value封装成一个node
//        然后调用key的hashCode方法获取key的哈希码
//
        String key = "Tom";

        int hash = key.hashCode();

        int length = 16; // HashMap 默认初始容量

        int index = hash & (length - 1);

        System.out.println("key: " + key);
        System.out.println("hashCode: " + hash);
        System.out.println("index: " + index);
    }
}
/*
*
* */
