public class JaggedArray {
    public static void main(String[] args) {
        int[][] data = new int[3][];

        data[0] = new int[] {1, 2};
        data[1] = new int[] {3, 4, 5};
        data[2] = new int[] {6, 7, 8, 9};

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(data[i][j] + " ");
            }
            System.out.println();
        }
    }
}
