package com.steven.algorithms.arrays;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RemoveElementTest {

    private final RemoveElement solution = new RemoveElement();

    @Test
    void testExample1() {
        assertRemoval(new int[]{3, 2, 2, 3}, 3, 2, 2, 2);
    }

    @Test
    void testExample2() {
        assertRemoval(new int[]{0, 1, 2, 2, 3, 0, 4, 2}, 2, 5, 0, 1, 4, 0, 3);
    }

    @Test
    void testEmptyArray() {
        assertRemoval(new int[0], 1, 0);
    }

    @Test
    void testSingleElementEqualToValue() {
        assertRemoval(new int[]{7}, 7, 0);
    }

    @Test
    void testSingleElementDifferentFromValue() {
        assertRemoval(new int[]{7}, 3, 1, 7);
    }

    @Test
    void testRepeatedElements() {
        assertRemoval(new int[]{1, 2, 2, 3, 2}, 2, 2, 1, 3);
    }

    @Test
    void testAllElementsEqualToValue() {
        assertRemoval(new int[]{5, 5, 5}, 5, 0);
    }

    @Test
    void testNoElementsEqualToValue() {
        assertRemoval(new int[]{1, 2, 3}, 4, 3, 1, 2, 3);
    }

    private void assertRemoval(int[] nums, int val, int expectedK, int... expectedElements) {
        int k = solution.removeElement(nums, val);

        assertAll(
            () -> assertEquals(expectedK, k, "returned k"),
            () -> {
                int[] actualElements = Arrays.copyOf(nums, k);
                int[] sortedExpectedElements = expectedElements.clone();
                Arrays.sort(actualElements);
                Arrays.sort(sortedExpectedElements);
                assertArrayEquals(sortedExpectedElements, actualElements, "first k elements");
            }
        );
    }
}
