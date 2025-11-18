import java.util.Random;
import java.util.Scanner;

public class Main {
    public static final int SIZE = 8;

    public static void printColors(int[][] colors) {
        System.out.println("Исходная матрица:");
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", colors[i][j]);
            }
            System.out.println();
        }

    }

    static void main(String[] args) {
        int[][] colors = new int[SIZE][SIZE];
        int[][] rotatedColors = new int[SIZE][SIZE];

        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                colors[i][j] = random.nextInt(256);
            }
        }
        printColors(colors);
        rotating(colors, rotatedColors);
        printRotatedColours(rotatedColors);
    }

    public static int[][] rotating(int[][] colors, int[][] rotatedColors) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите угол поворота: 90, 180 или 270");

        while (true) {
            String input = scanner.nextLine();
            if (input.equals("end")) {
                break;
            }
            int operation = Integer.parseInt(input);
            switch (operation) {
                case 90:
                    printColors(colors);
                    System.out.println();
                    System.out.println("Матрица с поворотом на 90 градусов:");
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                            rotatedColors[j][SIZE - i - 1] = colors[i][j];

                        }

                    }
                    printRotatedColours(rotatedColors);
                    break;

                case 180:
                    printColors(colors);
                    System.out.println();
                    System.out.println("Матрица с поворотом на 180 градусов:");
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                            rotatedColors[SIZE - i - 1][SIZE - j - 1] = colors[i][j];
                        }
                    }
                    printRotatedColours(rotatedColors);
                    break;

                case 270:
                    printColors(colors);
                    System.out.println();
                    System.out.println("Матрица с поворотом на 270 градусов:");
                    for (int i = 0; i < SIZE; i++) {
                        for (int j = 0; j < SIZE; j++) {
                            rotatedColors[i][SIZE - j - 1] = colors[i][j];
                        }
                    }
                    printRotatedColours(rotatedColors);
                    break;
            }
        }
        return rotatedColors;
    }

    public static void printRotatedColours(int[][] rotatedColors) {

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", rotatedColors[i][j]);
            }
            System.out.println();
        }
    }
}








