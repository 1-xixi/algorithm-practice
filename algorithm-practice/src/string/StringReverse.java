package string;
/*字符串反转*/
public class StringReverse {
    public static void main(String[] args) {
        String str = "abcd";
        char[] arr = str.toCharArray();
        int left = 0;
        int right =arr.length - 1;
            while (left < right) {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        System.out.println(new String(arr));
    }
}
/*
* 双指针 (Two Pointer)*/