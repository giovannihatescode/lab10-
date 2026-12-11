public class SearchComparison {

    // Linear Search
    public static int linearSearch(int[] arr, int key) {
        int comparisonCounter = 0;

        // Check each element one at a time
        for (int i = 0; i < arr.length; i++) {
            comparisonCounter++;

            if (arr[i] == key) {
                System.out.println("Comparisons: " + comparisonCounter);
                return i;
            }
        }

        System.out.println("Comparisons: " + comparisonCounter);
        return -1;
    }

    // Binary Search
    public static int binarySearch(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;
        int comparisonCounter = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisonCounter++;

            // Check if the middle element matches
            if (arr[mid] == key) {
                System.out.println("Comparisons: " + comparisonCounter);
                return mid;
            }

            // Search the left half
            if (key < arr[mid]) {
                high = mid - 1;
            } else {
                // Search the right half
                low = mid + 1;
            }
        }

        System.out.println("Comparisons: " + comparisonCounter);
        return -1;
    }

    public static void main(String[] args) {
        int[] unsortedData = {22, 8, 12, 1, 9, 30, 4, 15};
        int[] sortedData = {1, 4, 8, 9, 12, 15, 22, 30};

        System.out.println("--- Lab 1: Search Algorithm Implementation ---");

        System.out.println("Linear Search (Unsorted):");
        System.out.println("Find 9: Index " + linearSearch(unsortedData, 9));
        System.out.println("Find 3: Index " + linearSearch(unsortedData, 3));

        System.out.println("\nBinary Search (Sorted):");
        System.out.println("Find 9: Index " + binarySearch(sortedData, 9));
        System.out.println("Find 3: Index " + binarySearch(sortedData, 3));
        System.out.println("Find 30: Index " + binarySearch(sortedData, 30));

        // Compare both algorithms
        System.out.println("\nComparison Test:");
        System.out.println("Linear Search for 30:");
        System.out.println("Index: " + linearSearch(sortedData, 30));

        System.out.println("Binary Search for 30:");
        System.out.println("Index: " + binarySearch(sortedData, 30));

        // Test binary search on unsorted data
        System.out.println("\nBinary Search (Unsorted):");
        System.out.println("Find 22: Index " + binarySearch(unsortedData, 22));
    }
}