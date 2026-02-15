import java.util.Arrays;

public class SurveyHeap {

    public static class WordFreq {
        String word;
        int frequency;

        WordFreq(String word, int frequency){
            this.word = word;
            this.frequency = frequency;
        }

        @Override
        public String toString() {
            return word + " (" + frequency + ")";
        }
    }

    public static void maxHeapify(WordFreq[] arr, int heapSize, int i)
    {
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int largest = i;

        if (left < heapSize && arr[left].frequency > arr[largest].frequency) {
            largest = left;
        }

        if (right < heapSize && arr[right].frequency > arr[largest].frequency) {
            largest = right;
        }

        if (largest != i) {
            // swap
            WordFreq temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            // recursively heapify affected subtree
            maxHeapify(arr, heapSize, largest);
        }
    }

    public static void buildMaxHeap(WordFreq[] arr) {
        int heapSize = arr.length;

        // Start at last non-leaf node
        for (int i = heapSize / 2 - 1; i >= 0; i--) {
            maxHeapify(arr, heapSize, i);
        }
    }

    public static void main(String[] args) {
        WordFreq[] phrases = {
        new WordFreq("happy", 400),
        new WordFreq("satisfied", 100),
        new WordFreq("neutral", 300),
        new WordFreq("would buy again", 200),
        new WordFreq("terrible", 160),
        new WordFreq("inconvenient", 900),
        new WordFreq("difficult to use", 100),
        new WordFreq("easy to use", 140),
        new WordFreq("would recommend to friends", 800),
        new WordFreq("visit the store", 700)
        };

        System.out.println("Before heapify:");
        for (WordFreq wf : phrases) {
            System.out.println(wf);
        }

        buildMaxHeap(phrases);

        System.out.println("\nAfter BUILD-MAX-HEAP:");
        for (WordFreq wf : phrases) {
            System.out.println(wf);
        }
    }
}
