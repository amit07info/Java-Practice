package Session12;

public class Lab012 {
    public static void main(String[] args) {

        int[][] arr = {
                {1, 43, 90},
                {60, 0, 0},
                {50, 75, 1000}
        };

        // Find the maximum value
        int max = arr[0][0];
        int min = arr[0][0];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {

                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
                if (arr[i][j] < min) {
                    min = arr[i][j];
                }
            }
        }

        System.out.println("The Maximum value in the 2D array is: " + max);
        System.out.println("The Maximum value in the 2D array is: " + min);
    }
}
