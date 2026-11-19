package org.example;

//Med
//Given a signed 32-bit integer x, return x with its digits reversed.
// If reversing x causes the value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.
public class ReverseInt {
    static void main() {
        System.out.println(reverseInt(123));//321
        System.out.println(reverseInt(-123));//-321
        System.out.println(reverseInt(120));//21
        System.out.println(reverseInt(-12));//-21
    }

    private static int reverseInt(int num) {
        int[] arr = intToArray(num);
        int rev = 0;
        for (int i = 0; i < arr.length; i++) {
            rev = (int) (rev + arr[i] * Math.pow(10, i));
        }
        return rev;
    }

    private static int[] intToArray(int num) {
        int positionCount = getPositionCount(num);
        int[] rez = new int[positionCount];
        for (int i = rez.length - 1; num != 0; num /= 10, i--) {
            rez[i] = num % 10;
        }
        return rez;
    }

    private static int getPositionCount(int num) {
        int position=0;
        for(;num!=0; num/=10) position++;
        return position;
    }

}
