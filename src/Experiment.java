public class Experiment {

    Sorter sorter = new Sorter();
    Searcher searcher = new Searcher();

    long measureSortTime(int[] arr, String type) {
        int[] copy = arr.clone();

        long start = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else {
            sorter.advancedSort(copy);
        }

        long end = System.nanoTime();
        return end - start;
    }

    long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();

        searcher.search(arr, target);

        long end = System.nanoTime();
        return end - start;
    }

    void runAllExperiments() {
        int[] sizes = {10, 100, 1000};

        for (int size : sizes) {
            System.out.println("\nArray size: " + size);

            int[] randomArray = sorter.generateRandomArray(size);

            // сортированный массив
            int[] sortedArray = randomArray.clone();
            sorter.basicSort(sortedArray);

            // 🔸 SORT TESTS
            System.out.println("Random array:");
            System.out.println("Bubble: " + measureSortTime(randomArray, "basic"));
            System.out.println("Merge: " + measureSortTime(randomArray, "advanced"));

            System.out.println("Sorted array:");
            System.out.println("Bubble: " + measureSortTime(sortedArray, "basic"));
            System.out.println("Merge: " + measureSortTime(sortedArray, "advanced"));

            // 🔸 SEARCH TEST
            int target = randomArray[size / 2];

            System.out.println("Search time: " + measureSearchTime(randomArray, target));
        }
    }
}
