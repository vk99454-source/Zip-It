package org.example;

import java.util.ArrayList;
import java.util.List;

public class App {

    public static <T> List<T> zip(List<T> firstList, List<T> secondList) {
        List<T> zippedList = new ArrayList<>();

        int largestSize;

        if (firstList.size() > secondList.size()) {
            largestSize = firstList.size();
        } else {
            largestSize = secondList.size();
        }

        for (int i = 0; i < largestSize; i++) {
            if (i < firstList.size()) {
                zippedList.add(firstList.get(i));
            }

            if (i < secondList.size()) {
                zippedList.add(secondList.get(i));
            }
        }

        return zippedList;
    }

    public static void main(String[] args) {
        List<Integer> nums1 = List.of(1, 3, 5, 7);
        List<Integer> nums2 = List.of(2, 4, 6, 8);

        List<Integer> mergedNumbers = zip(nums1, nums2);

        System.out.println(mergedNumbers);
    }
}