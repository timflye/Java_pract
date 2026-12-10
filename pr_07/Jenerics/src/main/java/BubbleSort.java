public final class BubbleSort {
    private BubbleSort() {
    }

    /**
     * Сортирует массив по возрастанию.
     * T extends Comparable<? super T> позволяет сравнивать
     * элементы с учётом их естественного порядка.
     */
    public static <T extends Comparable<? super T>> void sort(T[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j].compareTo(array[j + 1]) > 0) {
                    T temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }
}
