package fundamentals;
public class TwoDimensionalArrayDemo {
    public static void main(String[] args) {
        int[][] parkingFloors = {{1, 2, 3}, {4, 5, 6}};
        for (int i = 0; i < parkingFloors.length; i++) {
            for (int j = 0; j < parkingFloors[i].length; j++) {
                System.out.print(parkingFloors[i][j] + " ");
            }
            System.out.println();
        }
    }
}