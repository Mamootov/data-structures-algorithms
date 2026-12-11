public class Main {
    public static void main(String[] args) {
        // 3D array test
        NDArray arr3D = new NDArray(2, 3, 4);
        System.out.println("Created 3D array (2 x 3 x 4), total elements = " + arr3D.getSize());

        arr3D.assign(new int[]{0, 0, 0}, 10);
        arr3D.assign(new int[]{0, 2, 3}, 25);
        arr3D.assign(new int[]{1, 1, 2}, 77);
        arr3D.assign(new int[]{1, 2, 3}, 99);

        int[][] testPoints = {
            {0, 0, 0},
            {0, 2, 3},
            {1, 1, 2},
            {1, 2, 3}
        };

        for (int i = 0; i < testPoints.length; i++) {
            int[] idx = testPoints[i];
            int offset = arr3D.getOffset(idx);
            int value = arr3D.read(idx);
            System.out.println(
                "arr3D[" + idx[0] + "][" + idx[1] + "][" + idx[2] + "] = " + value
                + " | offset = " + offset
                + " | byte offset = " + (offset * Integer.BYTES) + " bytes"
            );
        }

        // 2D array test
        System.out.println("\n2D array (3 x 3):");
        NDArray arr2D = new NDArray(3, 3);
        int counter = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr2D.assign(new int[]{i, j}, counter++);
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr2D.read(i, j) + "\t");
            }
            System.out.println();
        }

        // exception tests
        System.out.println("\nException tests:");

        try {
            new NDArray();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught empty dimensions: " + e.getMessage());
        }

        try {
            new NDArray(2, -3, 4);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid dimension: " + e.getMessage());
        }

        try {
            arr3D.read(1, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught wrong dimension count: " + e.getMessage());
        }

        try {
            arr3D.assign(new int[]{1, 3, 0}, 50);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught out of bounds: " + e.getMessage());
        }

        try {
            arr3D.read((int[]) null);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught null indices: " + e.getMessage());
        }
    }
}
