package com.example.nthfinder.algorithm;

import java.util.List;
import java.util.PriorityQueue;
import java.util.Collections;

public class NthSmallestFinder {
    public static int findNthSmallest(List<Integer> numbers, int n) {
        if (n == 1) {
            return Collections.min(numbers);
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for(int num : numbers) {
            if(maxHeap.size() < n) {
                maxHeap.offer(num);
            } else if (num < maxHeap.peek()) {
                maxHeap.poll();
                maxHeap.offer(num);
            }
        }

        return maxHeap.peek();

    }
}
