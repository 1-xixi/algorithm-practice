package string;
/*字符串基础
* */
public class stringbasic {
    public static void main(String[] args) {
//        tring 常用基础操作
        String str = "Java String";
        // 获取长度
        System.out.println("长度：" + str.length()); // 输出：10
        // 获取索引为 2 的字符
        System.out.println("索引 2 的字符：" + str.charAt(2)); // 输出：v
        // 查找子串 "String" 的索引
        System.out.println("子串索引：" + str.indexOf("String")); // 输出：5
//字符串比较
        String s1 = "Hello";
        String s2 = "hello";
        String s3 = new String("Hello");

        // 错误示范：== 比较地址
        System.out.println(s1 == s3); // false（地址不同）
        // 正确示范：equals 比较内容
        System.out.println(s1.equals(s3)); // true（内容相同）
        // 忽略大小写比较
        System.out.println(s1.equalsIgnoreCase(s2)); // true

    }
}
