# 0027. Remove Element

**Platform:** LeetCode  
**Difficulty:** Easy  
**Language:** Java  
**Topic:** Arrays, Two Pointers  
**Status:** Solved

[View problem on LeetCode](https://leetcode.com/problems/remove-element/)

## Problem Description

Given an integer array `nums` and an integer `val`, remove all occurrences of `val` in-place. Return the number of elements that are not equal to `val`. The order of the remaining elements does not matter.

### Example

**Input:**
```text
nums = [3, 2, 2, 3]
val = 3
```

**Output:**
```text
k = 2, nums = [2, 2, _, _]
```

**Explanation:** The first two elements after removal are `2` and `2`.

## My Approach

I used a counter to track the next position for a value that is not equal to `val`. The loop copies qualifying values into the beginning of the array and returns the counter.

The implementation is preserved as originally provided. Its loop condition stops before the last index, so it does not process the final array element.

## Complexity Analysis

- **Time Complexity:** O(n) — The loop runs over the array except for its final element.
- **Space Complexity:** O(1) — The algorithm uses a fixed number of local variables.

## Unit Tests

The solution is tested using **JUnit 5**.

The tests cover:

- The official examples.
- Empty and single-element arrays.
- Repeated elements.
- Arrays where all elements equal `val`.
- Arrays where no elements equal `val`.
- Both the returned `k` and the unordered contents of the first `k` positions.

Run the tests from the project root:

```bash
mvn -Dtest=RemoveElementTest test
```

## Project Files

**Solution:** `src/main/java/com/steven/algorithms/arrays/RemoveElement.java`

**Tests:** `src/test/java/com/steven/algorithms/arrays/RemoveElementTest.java`

---

**Solution implemented manually as part of my Java problem-solving practice.**
