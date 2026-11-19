package org.example;

public class RemoveFromListNode {
    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    static ListNode build(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : arr) {
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        return dummy.next;
    }

    // Преобразовать список в массив (для сравнения)
    static int[] toArray(ListNode head) {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        while (head != null) {
            list.add(head.val);
            head = head.next;
        }
        return list.stream().mapToInt(i -> i).toArray();
    }

    public static void main(String[] args) {
        // Пример 1
        ListNode head1 = build(new int[]{1, 2, 3, 4, 5});
        ListNode res1 = removeNthFromEnd(head1, 2);
        System.out.println(java.util.Arrays.toString(toArray(res1)));  // [1, 2, 3, 5]

        // Пример 2
        ListNode head2 = build(new int[]{1});
        ListNode res2 = removeNthFromEnd(head2, 1);
        System.out.println(java.util.Arrays.toString(toArray(res2)));  // []

        // Пример 3 (удаление головы)
        ListNode head3 = build(new int[]{1, 2});
        ListNode res3 = removeNthFromEnd(head3, 2);
        System.out.println(java.util.Arrays.toString(toArray(res3)));  // [2]
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {

        return head;
    }

}
