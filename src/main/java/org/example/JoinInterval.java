package org.example;

public class JoinInterval {
    static void main() {
        int[] num = {2, 3, 5, 6, 7, 8, 9, 11, 20, 21, 22};
        System.out.println(joinInterval(num));//"1-3,5-9,11,20-22"

    }

    public static String joinInterval(int[] arr) {
        StringBuilder s = new StringBuilder();
        s.append(arr[0]);
        int last = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] + 1 < arr[i]) {
                if (arr[i - 1] != last) {
                    s.append("-").append(arr[i - 1]);
                }
                s.append(",").append(arr[i]);
                last = arr[i];
            } else if (i == arr.length - 1) {
                s.append("-").append(arr[i]);
            }
        }
        return s.toString();
    }
}
