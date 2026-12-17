import java.util.Random;
import java.util.Scanner;

public class MatrixRotation {

    public static final int SIZE = 8;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] colors = createMatrix();

        System.out.println("Исходная матрица:");
        printMatrix(colors);

        boolean running = true;
        while (running) {
            String command = readCommand(scanner);

            if ("end".equalsIgnoreCase(command)) {
                running = false;
                System.out.println("Работа программы завершена.");
                break;
            }

            int angle = parseAngle(command);
            if (angle == -1) {
                System.out.println("Некорректный ввод. Допустимые значения: 90, 180, 270 или end.");
                continue;
            }

            colors = rotate(colors, angle);

            System.out.println("Матрица после поворота на " + angle + " градусов по часовой стрелке:");
            printMatrix(colors);
        }

        scanner.close();
    }

    // Создание матрицы со случайными значениями от 0 до 255
    private static int[][] createMatrix() {
        int[][] matrix = new int[SIZE][SIZE];
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                matrix[i][j] = random.nextInt(256);
            }
        }
        return matrix;
    }

    // Вывод матрицы на экран
    private static void printMatrix(int[][] matrix) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", matrix[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    // Чтение команды пользователя
    private static String readCommand(Scanner scanner) {
        System.out.print("Введите угол поворота (90, 180, 270) или команду end для выхода: ");
        return scanner.next().trim();
    }

    // Разбор строки в угол поворота; возвращает -1 при некорректном вводе
    private static int parseAngle(String command) {
        int angle;
        try {
            angle = Integer.parseInt(command);
        } catch (NumberFormatException e) {
            return -1;
        }
        if (angle == 90 || angle == 180 || angle == 270) {
            return angle;
        }
        return -1;
    }

    // Поворот матрицы на заданный угол по часовой стрелке
    private static int[][] rotate(int[][] colors, int angle) {
        int[][] rotatedColors = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                switch (angle) {
                    case 90:
                        rotatedColors[i][j] = colors[SIZE - 1 - j][i];
                        break;
                    case 180:
                        rotatedColors[i][j] = colors[SIZE - 1 - i][SIZE - 1 - j];
                        break;
                    case 270:
                        rotatedColors[i][j] = colors[j][SIZE - 1 - i];
                        break;
                    default:
                        throw new IllegalArgumentException("Неподдерживаемый угол: " + angle);
                }
            }
        }
        return rotatedColors;
    }
}