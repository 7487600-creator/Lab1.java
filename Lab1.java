import java.util.Random;

public class Lab1 {
    public static void main(String[] args) {
        // Виведення прізвища, ініціалів та групи розробника
        System.out.println("Розробник: Ремiнний Олексiй, група Бст-F2-25-1-ПI\n");

        int n = 3;
        int[][] A = new int[n][n];
        Random random = new Random();

        // Формування матриці випадковими числами від -10 до 10
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = random.nextInt(21) - 10; 
            }
        }

        // Виведення матриці А
        System.out.println("матриця А:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%4d", A[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        // Знаходження сум елементів діагоналей
        int sumMainDiagonal = 0;
        int sumAntiDiagonal = 0;

        for (int i = 0; i < n; i++) {
            sumMainDiagonal += A[i][i]; 
            sumAntiDiagonal += A[i][n - 1 - i]; 
        }

        // Виведення результатів
        System.out.println("суми елементiв головних дiагоналей:");
        System.out.println("Головна дiагональ: " + sumMainDiagonal);
        System.out.println("Побiчна дiагональ: " + sumAntiDiagonal);
        System.out.println("Загальна сума обох дiагоналей: " + (sumMainDiagonal + sumAntiDiagonal));
    }
}