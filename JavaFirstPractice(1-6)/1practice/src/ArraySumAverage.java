public class ArraySumAverage {
    public static void main(String[] args) {

        int[] arr = {4, 8, 15, 16, 23, 42};

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        double average = (double) sum / arr.length;

        System.out.println("Сумма элементов массива: " + sum);
        System.out.printf("Среднее арифметическое элементов: %.3f%n", average);
    }
}
