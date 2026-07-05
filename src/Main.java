import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj k: ");
        int k = scanner.nextInt();

        KNN knn = new KNN("iris_training.txt", k);
        knn.classifyTestSet("iris_test.txt");

        String emptyline = scanner.nextLine();
        knn.loadingAndClassifyVectorsFromKeyboard();
    }

}