public class Matriz {
    public static void main(String[] args) {
        int[][] numero = new int[3][3];
        numero[0][0] = 5;
        numero[0][1] = 6;
        numero[0][2] = 7;

        numero[1][0] = 10;
        numero[1][1] = 9;
        numero[1][2] = 15;

        numero[2][0] = 14;
        numero[2][1] = 16;
        numero[2][2] = 26;

        for (int i = 0; i < numero.length; i++) {
            for (int j = 0; j < numero[i].length; j++) {
                System.out.print(numero[i][j] + " \t");

            }
            System.out.println();
        }

    }

}
