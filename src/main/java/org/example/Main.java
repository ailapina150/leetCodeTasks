//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

void main() {

    int i = 1;
    modify(i);
    System.out.println(i);
    int[] j = new int[]{1};
    modify(j);
    System.out.println(j[0]);

    int[][] matrixA = {{1, 2, 7}, {3, 4, 9}, {3, 4, 5}};
    int[][] matrixB = {{2, 1, 8}, {6, 3, 6}, {3, 1, 9}};
    print(matrixA);
    System.out.println("");
    print(matrixB);

}

void modify(int f) {
    System.out.println("function modify run with " + f);
    f++;
}

void modify(int[] f) {
    System.out.println("function add modify with " + f[0]);
    f[0]++;
}

public static  void print(int[][] matrixA) {
    for (int[] i : matrixA) {
        for (int j : i) {
            System.out.print(j + " ");
        }
        System.out.println("");
    }
}


