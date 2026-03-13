package hashmap;

import java.util.HashMap;
//用 key 找 value 的数据结构。
//O(1) 直接定位 时间复杂度小;对比普通数组查找要挨个找 O(n)

public class hashmapbasic {
    public static void main(String[] args) {
//   规定数据类型
        HashMap<String,Integer> map = new HashMap<>();
        map.put("tom",12);
        map.put("Lucy", 20);
        map.put("Jack", 25);
        System.out.println(map.get("Tom"));
        System.out.println(map.containsKey("Lucy"));
        System.out.println(map.remove("Lucy"));
//        遍历
        for(String key : map.keySet()){
            System.out.println(key + " " + map.get(key));
        }

    }

}

/*HashMap 的特点：1.无序 2.key不能重复，旧值会被覆盖 3.key可以为null，但是只能有一个null key
面试题：
1.HashMap 为什么快：hash算法计算数组下标
平均复杂度 O(1)
2.HashMap 底层结构：数组 + 链表 + 红黑树
3.Hash冲突是：两个不同的 key算出的数组位置一样
hash冲突怎么解决：链地址法（链表），JDK8 优化为 红黑树
* */
/*
* HashMap底层是数组 + 链表 + 红黑树结构。
数组用于存储桶位置，通过hash计算下标。
当多个元素hash冲突时，会形成链表。
当链表长度超过8且数组容量大于64时，
链表会转换为红黑树，提高查询效率。
* */