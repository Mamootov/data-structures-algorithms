public class NDArray {
    private int[] data;
    private int[] shape;
    private int[] strides;

    public NDArray(int... dimensions) {
        if (dimensions == null || dimensions.length == 0) {
            throw new IllegalArgumentException("Dimensions cannot be null or empty.");
        }

        int numDims = dimensions.length;
        this.shape = new int[numDims];
        long totalSize = 1;

        for (int i = 0; i < numDims; i++) {
            if (dimensions[i] <= 0) {
                throw new IllegalArgumentException("Dimension sizes must be positive.");
            }
            this.shape[i] = dimensions[i];
            totalSize *= dimensions[i];

            if (totalSize > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Total array size exceeds maximum limit.");
            }
        }

        // row-major strides
        this.strides = new int[numDims];
        int currentStride = 1;
        for (int i = numDims - 1; i >= 0; i--) {
            this.strides[i] = currentStride;
            currentStride *= this.shape[i];
        }

        this.data = new int[(int) totalSize];
    }

    // calculate 1D offset in row-major order
    public int getOffset(int... indices) {
        if (indices == null) {
            throw new IllegalArgumentException("Indices cannot be null.");
        }
        if (indices.length != shape.length) {
            throw new IllegalArgumentException(
                "Expected " + shape.length + " indices, but got " + indices.length + "."
            );
        }

        int offset = 0;
        for (int i = 0; i < indices.length; i++) {
            if (indices[i] < 0 || indices[i] >= shape[i]) {
                throw new IndexOutOfBoundsException(
                    "Index " + indices[i] + " is out of bounds for dimension " + i
                    + " (valid range: 0 to " + (shape[i] - 1) + ")."
                );
            }
            offset += indices[i] * strides[i];
        }

        return offset;
    }

    public void assign(int[] indices, int value) {
        int offset = getOffset(indices);
        data[offset] = value;
    }

    public int read(int... indices) {
        int offset = getOffset(indices);
        return data[offset];
    }

    public int getSize() {
        return data.length;
    }
}
