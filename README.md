# 🚀 Dr. G. Vishwanathan Challenge — 50 Days of DSA

Welcome to my **50 Days of Coding & DSA Challenge**, inspired by the **Dr. G. Vishwanathan Challenge**.

The goal of this challenge is to build consistency, strengthen my Data Structures & Algorithms fundamentals, and improve my problem-solving skills by solving at least one coding problem every day for 50 days.

---

## 🎯 Challenge Goals

* 📚 Strengthen DSA fundamentals
* 🧠 Improve problem-solving and logical thinking
* 💻 Practice C++
* 🔥 Maintain consistency for 50 consecutive days
* 📈 Track my progress and learning
* 🚀 Become better at competitive programming and technical interviews

---

## 📅 Progress

| Day | Problem                                                           | Platform | Topic       | Language | Status   |
| --- | ----------------------------------------------------------------- | -------- | ----------- | -------- | -------- |
| 1   | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | LeetCode | Linked List | C++      | ✅ Solved |
| 2   | —                                                                 | —        | —           | —        | ⏳        |
| 3   | —                                                                 | —        | —           | —        | ⏳        |
| 4   | —                                                                 | —        | —           | —        | ⏳        |
| 5   | —                                                                 | —        | —           | —        | ⏳        |
| ... | ...                                                               | ...      | ...         | ...      | ...      |
| 50  | —                                                                 | —        | —           | —        | ⏳        |

---

# 🟢 Day 1 — Add Two Numbers

### 🔗 Problem

**LeetCode #2 — Add Two Numbers**

Given two non-empty linked lists representing two non-negative integers, where the digits are stored in reverse order, add the two numbers and return the sum as a linked list.

### 💡 Approach

The solution traverses both linked lists simultaneously.

At every node:

```text
sum = digit1 + digit2 + carry
```

Then:

```text
digit = sum % 10
carry = sum / 10
```

A dummy node is used to simplify the construction of the resulting linked list.

### 🧠 Concepts Learned

* Singly Linked Lists
* Linked List Traversal
* Carry Handling
* Dummy Node
* Pointer Manipulation

### ⏱️ Complexity

**Time Complexity:** `O(max(m, n))`

**Space Complexity:** `O(max(m, n))`

---

## 💻 Solution

```cpp
class Solution {
public:
    ListNode* addTwoNumbers(ListNode* l1, ListNode* l2) {

        ListNode* dummy = new ListNode(0);
        ListNode* curr = dummy;

        int carry = 0;

        while (l1 != nullptr || l2 != nullptr || carry != 0) {

            int sum = carry;

            if (l1 != nullptr) {
                sum += l1->val;
                l1 = l1->next;
            }

            if (l2 != nullptr) {
                sum += l2->val;
                l2 = l2->next;
            }

            carry = sum / 10;

            curr->next = new ListNode(sum % 10);
            curr = curr->next;
        }

        return dummy->next;
    }
};
```

---

## 📊 Challenge Tracker

**Progress:** `1 / 50` ✅

```text
Day 01 █░░░░░░░░░ 2%
```

---

## 🔥 Daily Commitment

> **One problem a day. One step closer to becoming a better problem solver.**

I’ll be updating this README throughout the challenge to document my progress, solutions, concepts learned, and challenges faced.

---

### 📌 Challenge Started

**Day 1 — 29 August 2026**

### 🏁 Target

**50 Days → 50+ Problems → Stronger DSA Fundamentals 🚀**

---

⭐ If you find this journey useful, feel free to follow along!

<!---LeetCode Topics Start-->
# LeetCode Topics
## Linked List
| Problem Name | Difficulty |
| ------- | ------- |
| [0024-swap-nodes-in-pairs](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0024-swap-nodes-in-pairs/) | Medium |
| [0025-reverse-nodes-in-k-group](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0025-reverse-nodes-in-k-group/) | Hard |
| [0061-rotate-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0061-rotate-list/) | Medium |
| [0083-remove-duplicates-from-sorted-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0083-remove-duplicates-from-sorted-list/) | Easy |
| [0092-reverse-linked-list-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0092-reverse-linked-list-ii/) | Medium |
| [0141-linked-list-cycle](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0141-linked-list-cycle/) | Easy |
| [0142-linked-list-cycle-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0142-linked-list-cycle-ii/) | Medium |
| [0143-reorder-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0143-reorder-list/) | Medium |
| [0206-reverse-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0206-reverse-linked-list/) | Easy |
| [0234-palindrome-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0234-palindrome-linked-list/) | Easy |
| [0876-middle-of-the-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0876-middle-of-the-linked-list/) | Easy |
| [2074-reverse-nodes-in-even-length-groups](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2074-reverse-nodes-in-even-length-groups/) | Medium |
| [2487-remove-nodes-from-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2487-remove-nodes-from-linked-list/) | Medium |
## Array
| Problem Name | Difficulty |
| ------- | ------- |
| [0004-median-of-two-sorted-arrays](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0004-median-of-two-sorted-arrays/) | Hard |
| [0015-3sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0015-3sum/) | Medium |
| [0016-3sum-closest](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0016-3sum-closest/) | Medium |
| [0018-4sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0018-4sum/) | Medium |
| [0033-search-in-rotated-sorted-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0033-search-in-rotated-sorted-array/) | Medium |
| [0034-find-first-and-last-position-of-element-in-sorted-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0034-find-first-and-last-position-of-element-in-sorted-array/) | Medium |
| [0039-combination-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0039-combination-sum/) | Medium |
| [0046-permutations](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0046-permutations/) | Medium |
| [0053-maximum-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0053-maximum-subarray/) | Medium |
| [0056-merge-intervals](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0056-merge-intervals/) | Medium |
| [0057-insert-interval](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0057-insert-interval/) | Medium |
| [0074-search-a-2d-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0074-search-a-2d-matrix/) | Medium |
| [0075-sort-colors](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0075-sort-colors/) | Medium |
| [0152-maximum-product-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0152-maximum-product-subarray/) | Medium |
| [0162-find-peak-element](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0162-find-peak-element/) | Medium |
| [0209-minimum-size-subarray-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0209-minimum-size-subarray-sum/) | Medium |
| [0215-kth-largest-element-in-an-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0215-kth-largest-element-in-an-array/) | Medium |
| [0240-search-a-2d-matrix-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0240-search-a-2d-matrix-ii/) | Medium |
| [0275-h-index-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0275-h-index-ii/) | Medium |
| [0287-find-the-duplicate-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0287-find-the-duplicate-number/) | Medium |
| [0327-count-of-range-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0327-count-of-range-sum/) | Hard |
| [0347-top-k-frequent-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0347-top-k-frequent-elements/) | Medium |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0378-kth-smallest-element-in-a-sorted-matrix/) | Medium |
| [0410-split-array-largest-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0410-split-array-largest-sum/) | Hard |
| [0457-circular-array-loop](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0457-circular-array-loop/) | Medium |
| [0480-sliding-window-median](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0480-sliding-window-median/) | Hard |
| [0502-ipo](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0502-ipo/) | Hard |
| [0503-next-greater-element-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0503-next-greater-element-ii/) | Medium |
| [0525-contiguous-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0525-contiguous-array/) | Medium |
| [0560-subarray-sum-equals-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0560-subarray-sum-equals-k/) | Medium |
| [0581-shortest-unsorted-continuous-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0581-shortest-unsorted-continuous-subarray/) | Medium |
| [0621-task-scheduler](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0621-task-scheduler/) | Medium |
| [0630-course-schedule-iii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0630-course-schedule-iii/) | Hard |
| [0658-find-k-closest-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0658-find-k-closest-elements/) | Medium |
| [0692-top-k-frequent-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0692-top-k-frequent-words/) | Medium |
| [0713-subarray-product-less-than-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0713-subarray-product-less-than-k/) | Medium |
| [0724-find-pivot-index](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0724-find-pivot-index/) | Easy |
| [0739-daily-temperatures](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0739-daily-temperatures/) | Medium |
| [0852-peak-index-in-a-mountain-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0852-peak-index-in-a-mountain-array/) | Medium |
| [0862-shortest-subarray-with-sum-at-least-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0862-shortest-subarray-with-sum-at-least-k/) | Hard |
| [0871-minimum-number-of-refueling-stops](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0871-minimum-number-of-refueling-stops/) | Hard |
| [0875-koko-eating-bananas](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0875-koko-eating-bananas/) | Medium |
| [0904-fruit-into-baskets](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0904-fruit-into-baskets/) | Medium |
| [0918-maximum-sum-circular-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0918-maximum-sum-circular-subarray/) | Medium |
| [0973-k-closest-points-to-origin](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0973-k-closest-points-to-origin/) | Medium |
| [0974-subarray-sums-divisible-by-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0974-subarray-sums-divisible-by-k/) | Medium |
| [0977-squares-of-a-sorted-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0977-squares-of-a-sorted-array/) | Easy |
| [0986-interval-list-intersections](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0986-interval-list-intersections/) | Medium |
| [1004-max-consecutive-ones-iii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1004-max-consecutive-ones-iii/) | Medium |
| [1011-capacity-to-ship-packages-within-d-days](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1011-capacity-to-ship-packages-within-d-days/) | Medium |
| [1046-last-stone-weight](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1046-last-stone-weight/) | Easy |
| [1186-maximum-subarray-sum-with-one-deletion](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1186-maximum-subarray-sum-with-one-deletion/) | Medium |
| [1337-the-k-weakest-rows-in-a-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1337-the-k-weakest-rows-in-a-matrix/) | Easy |
| [1482-minimum-number-of-days-to-make-m-bouquets](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1482-minimum-number-of-days-to-make-m-bouquets/) | Medium |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1524-number-of-sub-arrays-with-odd-sum/) | Medium |
| [1749-maximum-absolute-sum-of-any-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1749-maximum-absolute-sum-of-any-subarray/) | Medium |
| [2226-maximum-candies-allocated-to-k-children](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2226-maximum-candies-allocated-to-k-children/) | Medium |
| [2567-minimum-score-by-changing-two-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2567-minimum-score-by-changing-two-elements/) | Medium |
| [2778-sum-of-squares-of-special-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2778-sum-of-squares-of-special-elements/) | Easy |
| [2897-apply-operations-on-array-to-maximize-sum-of-squares](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2897-apply-operations-on-array-to-maximize-sum-of-squares/) | Hard |
| [2913-subarrays-distinct-element-sum-of-squares-i](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2913-subarrays-distinct-element-sum-of-squares-i/) | Easy |
| [2916-subarrays-distinct-element-sum-of-squares-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2916-subarrays-distinct-element-sum-of-squares-ii/) | Hard |
| [3551-minimum-swaps-to-sort-by-digit-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/3551-minimum-swaps-to-sort-by-digit-sum/) | Medium |
| [3727-maximum-alternating-sum-of-squares](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/3727-maximum-alternating-sum-of-squares/) | Medium |
## Two Pointers
| Problem Name | Difficulty |
| ------- | ------- |
| [0015-3sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0015-3sum/) | Medium |
| [0016-3sum-closest](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0016-3sum-closest/) | Medium |
| [0018-4sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0018-4sum/) | Medium |
| [0061-rotate-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0061-rotate-list/) | Medium |
| [0075-sort-colors](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0075-sort-colors/) | Medium |
| [0141-linked-list-cycle](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0141-linked-list-cycle/) | Easy |
| [0142-linked-list-cycle-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0142-linked-list-cycle-ii/) | Medium |
| [0143-reorder-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0143-reorder-list/) | Medium |
| [0202-happy-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0202-happy-number/) | Easy |
| [0234-palindrome-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0234-palindrome-linked-list/) | Easy |
| [0287-find-the-duplicate-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0287-find-the-duplicate-number/) | Medium |
| [0295-find-median-from-data-stream](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0295-find-median-from-data-stream/) | Hard |
| [0457-circular-array-loop](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0457-circular-array-loop/) | Medium |
| [0567-permutation-in-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0567-permutation-in-string/) | Medium |
| [0581-shortest-unsorted-continuous-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0581-shortest-unsorted-continuous-subarray/) | Medium |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0653-two-sum-iv-input-is-a-bst/) | Easy |
| [0658-find-k-closest-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0658-find-k-closest-elements/) | Medium |
| [0844-backspace-string-compare](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0844-backspace-string-compare/) | Easy |
| [0876-middle-of-the-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0876-middle-of-the-linked-list/) | Easy |
| [0977-squares-of-a-sorted-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0977-squares-of-a-sorted-array/) | Easy |
| [0986-interval-list-intersections](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0986-interval-list-intersections/) | Medium |
| [2911-minimum-changes-to-make-k-semi-palindromes](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2911-minimum-changes-to-make-k-semi-palindromes/) | Hard |
## Sorting
| Problem Name | Difficulty |
| ------- | ------- |
| [0015-3sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0015-3sum/) | Medium |
| [0016-3sum-closest](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0016-3sum-closest/) | Medium |
| [0018-4sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0018-4sum/) | Medium |
| [0056-merge-intervals](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0056-merge-intervals/) | Medium |
| [0075-sort-colors](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0075-sort-colors/) | Medium |
| [0215-kth-largest-element-in-an-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0215-kth-largest-element-in-an-array/) | Medium |
| [0295-find-median-from-data-stream](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0295-find-median-from-data-stream/) | Hard |
| [0347-top-k-frequent-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0347-top-k-frequent-elements/) | Medium |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0378-kth-smallest-element-in-a-sorted-matrix/) | Medium |
| [0502-ipo](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0502-ipo/) | Hard |
| [0581-shortest-unsorted-continuous-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0581-shortest-unsorted-continuous-subarray/) | Medium |
| [0621-task-scheduler](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0621-task-scheduler/) | Medium |
| [0630-course-schedule-iii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0630-course-schedule-iii/) | Hard |
| [0658-find-k-closest-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0658-find-k-closest-elements/) | Medium |
| [0692-top-k-frequent-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0692-top-k-frequent-words/) | Medium |
| [0767-reorganize-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0767-reorganize-string/) | Medium |
| [0973-k-closest-points-to-origin](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0973-k-closest-points-to-origin/) | Medium |
| [0977-squares-of-a-sorted-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0977-squares-of-a-sorted-array/) | Easy |
| [1337-the-k-weakest-rows-in-a-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1337-the-k-weakest-rows-in-a-matrix/) | Easy |
| [2567-minimum-score-by-changing-two-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2567-minimum-score-by-changing-two-elements/) | Medium |
| [3551-minimum-swaps-to-sort-by-digit-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/3551-minimum-swaps-to-sort-by-digit-sum/) | Medium |
| [3727-maximum-alternating-sum-of-squares](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/3727-maximum-alternating-sum-of-squares/) | Medium |
## Binary Search
| Problem Name | Difficulty |
| ------- | ------- |
| [0004-median-of-two-sorted-arrays](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0004-median-of-two-sorted-arrays/) | Hard |
| [0033-search-in-rotated-sorted-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0033-search-in-rotated-sorted-array/) | Medium |
| [0034-find-first-and-last-position-of-element-in-sorted-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0034-find-first-and-last-position-of-element-in-sorted-array/) | Medium |
| [0074-search-a-2d-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0074-search-a-2d-matrix/) | Medium |
| [0162-find-peak-element](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0162-find-peak-element/) | Medium |
| [0209-minimum-size-subarray-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0209-minimum-size-subarray-sum/) | Medium |
| [0240-search-a-2d-matrix-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0240-search-a-2d-matrix-ii/) | Medium |
| [0275-h-index-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0275-h-index-ii/) | Medium |
| [0287-find-the-duplicate-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0287-find-the-duplicate-number/) | Medium |
| [0327-count-of-range-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0327-count-of-range-sum/) | Hard |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0378-kth-smallest-element-in-a-sorted-matrix/) | Medium |
| [0410-split-array-largest-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0410-split-array-largest-sum/) | Hard |
| [0658-find-k-closest-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0658-find-k-closest-elements/) | Medium |
| [0668-kth-smallest-number-in-multiplication-table](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0668-kth-smallest-number-in-multiplication-table/) | Hard |
| [0713-subarray-product-less-than-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0713-subarray-product-less-than-k/) | Medium |
| [0852-peak-index-in-a-mountain-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0852-peak-index-in-a-mountain-array/) | Medium |
| [0862-shortest-subarray-with-sum-at-least-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0862-shortest-subarray-with-sum-at-least-k/) | Hard |
| [0875-koko-eating-bananas](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0875-koko-eating-bananas/) | Medium |
| [1004-max-consecutive-ones-iii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1004-max-consecutive-ones-iii/) | Medium |
| [1011-capacity-to-ship-packages-within-d-days](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1011-capacity-to-ship-packages-within-d-days/) | Medium |
| [1337-the-k-weakest-rows-in-a-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1337-the-k-weakest-rows-in-a-matrix/) | Easy |
| [1482-minimum-number-of-days-to-make-m-bouquets](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1482-minimum-number-of-days-to-make-m-bouquets/) | Medium |
| [2226-maximum-candies-allocated-to-k-children](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2226-maximum-candies-allocated-to-k-children/) | Medium |
## Sliding Window
| Problem Name | Difficulty |
| ------- | ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0003-longest-substring-without-repeating-characters/) | Medium |
| [0030-substring-with-concatenation-of-all-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0030-substring-with-concatenation-of-all-words/) | Hard |
| [0076-minimum-window-substring](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0076-minimum-window-substring/) | Hard |
| [0209-minimum-size-subarray-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0209-minimum-size-subarray-sum/) | Medium |
| [0424-longest-repeating-character-replacement](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0424-longest-repeating-character-replacement/) | Medium |
| [0438-find-all-anagrams-in-a-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0438-find-all-anagrams-in-a-string/) | Medium |
| [0480-sliding-window-median](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0480-sliding-window-median/) | Hard |
| [0567-permutation-in-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0567-permutation-in-string/) | Medium |
| [0658-find-k-closest-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0658-find-k-closest-elements/) | Medium |
| [0713-subarray-product-less-than-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0713-subarray-product-less-than-k/) | Medium |
| [0862-shortest-subarray-with-sum-at-least-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0862-shortest-subarray-with-sum-at-least-k/) | Hard |
| [0904-fruit-into-baskets](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0904-fruit-into-baskets/) | Medium |
| [1004-max-consecutive-ones-iii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1004-max-consecutive-ones-iii/) | Medium |
## Prefix Sum
| Problem Name | Difficulty |
| ------- | ------- |
| [0209-minimum-size-subarray-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0209-minimum-size-subarray-sum/) | Medium |
| [0410-split-array-largest-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0410-split-array-largest-sum/) | Hard |
| [0525-contiguous-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0525-contiguous-array/) | Medium |
| [0560-subarray-sum-equals-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0560-subarray-sum-equals-k/) | Medium |
| [0713-subarray-product-less-than-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0713-subarray-product-less-than-k/) | Medium |
| [0724-find-pivot-index](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0724-find-pivot-index/) | Easy |
| [0862-shortest-subarray-with-sum-at-least-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0862-shortest-subarray-with-sum-at-least-k/) | Hard |
| [0974-subarray-sums-divisible-by-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0974-subarray-sums-divisible-by-k/) | Medium |
| [1004-max-consecutive-ones-iii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1004-max-consecutive-ones-iii/) | Medium |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1524-number-of-sub-arrays-with-odd-sum/) | Medium |
## Quicksort
| Problem Name | Difficulty |
| ------- | ------- |
| [0056-merge-intervals](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0056-merge-intervals/) | Medium |
| [0075-sort-colors](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0075-sort-colors/) | Medium |
## Bubble Sort
| Problem Name | Difficulty |
| ------- | ------- |
| [0075-sort-colors](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0075-sort-colors/) | Medium |
## String
| Problem Name | Difficulty |
| ------- | ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0003-longest-substring-without-repeating-characters/) | Medium |
| [0017-letter-combinations-of-a-phone-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0017-letter-combinations-of-a-phone-number/) | Medium |
| [0020-valid-parentheses](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0020-valid-parentheses/) | Easy |
| [0022-generate-parentheses](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0022-generate-parentheses/) | Medium |
| [0030-substring-with-concatenation-of-all-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0030-substring-with-concatenation-of-all-words/) | Hard |
| [0071-simplify-path](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0071-simplify-path/) | Medium |
| [0076-minimum-window-substring](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0076-minimum-window-substring/) | Hard |
| [0131-palindrome-partitioning](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0131-palindrome-partitioning/) | Medium |
| [0387-first-unique-character-in-a-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0387-first-unique-character-in-a-string/) | Easy |
| [0402-remove-k-digits](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0402-remove-k-digits/) | Medium |
| [0409-longest-palindrome](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0409-longest-palindrome/) | Easy |
| [0424-longest-repeating-character-replacement](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0424-longest-repeating-character-replacement/) | Medium |
| [0438-find-all-anagrams-in-a-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0438-find-all-anagrams-in-a-string/) | Medium |
| [0567-permutation-in-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0567-permutation-in-string/) | Medium |
| [0692-top-k-frequent-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0692-top-k-frequent-words/) | Medium |
| [0767-reorganize-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0767-reorganize-string/) | Medium |
| [0844-backspace-string-compare](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0844-backspace-string-compare/) | Easy |
| [1047-remove-all-adjacent-duplicates-in-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1047-remove-all-adjacent-duplicates-in-string/) | Easy |
| [1189-maximum-number-of-balloons](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1189-maximum-number-of-balloons/) | Easy |
| [1209-remove-all-adjacent-duplicates-in-string-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1209-remove-all-adjacent-duplicates-in-string-ii/) | Medium |
| [2911-minimum-changes-to-make-k-semi-palindromes](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2911-minimum-changes-to-make-k-semi-palindromes/) | Hard |
| [2914-minimum-number-of-changes-to-make-binary-string-beautiful](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2914-minimum-number-of-changes-to-make-binary-string-beautiful/) | Medium |
## Stack
| Problem Name | Difficulty |
| ------- | ------- |
| [0020-valid-parentheses](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0020-valid-parentheses/) | Easy |
| [0071-simplify-path](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0071-simplify-path/) | Medium |
| [0094-binary-tree-inorder-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0094-binary-tree-inorder-traversal/) | Easy |
| [0143-reorder-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0143-reorder-list/) | Medium |
| [0144-binary-tree-preorder-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0144-binary-tree-preorder-traversal/) | Easy |
| [0234-palindrome-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0234-palindrome-linked-list/) | Easy |
| [0402-remove-k-digits](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0402-remove-k-digits/) | Medium |
| [0503-next-greater-element-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0503-next-greater-element-ii/) | Medium |
| [0581-shortest-unsorted-continuous-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0581-shortest-unsorted-continuous-subarray/) | Medium |
| [0739-daily-temperatures](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0739-daily-temperatures/) | Medium |
| [0844-backspace-string-compare](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0844-backspace-string-compare/) | Easy |
| [1047-remove-all-adjacent-duplicates-in-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1047-remove-all-adjacent-duplicates-in-string/) | Easy |
| [1209-remove-all-adjacent-duplicates-in-string-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1209-remove-all-adjacent-duplicates-in-string-ii/) | Medium |
| [2487-remove-nodes-from-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2487-remove-nodes-from-linked-list/) | Medium |
## Simulation
| Problem Name | Difficulty |
| ------- | ------- |
| [0844-backspace-string-compare](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0844-backspace-string-compare/) | Easy |
## Greedy
| Problem Name | Difficulty |
| ------- | ------- |
| [0402-remove-k-digits](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0402-remove-k-digits/) | Medium |
| [0409-longest-palindrome](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0409-longest-palindrome/) | Easy |
| [0410-split-array-largest-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0410-split-array-largest-sum/) | Hard |
| [0502-ipo](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0502-ipo/) | Hard |
| [0581-shortest-unsorted-continuous-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0581-shortest-unsorted-continuous-subarray/) | Medium |
| [0621-task-scheduler](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0621-task-scheduler/) | Medium |
| [0630-course-schedule-iii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0630-course-schedule-iii/) | Hard |
| [0767-reorganize-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0767-reorganize-string/) | Medium |
| [0871-minimum-number-of-refueling-stops](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0871-minimum-number-of-refueling-stops/) | Hard |
| [2567-minimum-score-by-changing-two-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2567-minimum-score-by-changing-two-elements/) | Medium |
| [2897-apply-operations-on-array-to-maximize-sum-of-squares](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2897-apply-operations-on-array-to-maximize-sum-of-squares/) | Hard |
| [3723-maximize-sum-of-squares-of-digits](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/3723-maximize-sum-of-squares-of-digits/) | Medium |
| [3727-maximum-alternating-sum-of-squares](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/3727-maximum-alternating-sum-of-squares/) | Medium |
## Monotonic Stack
| Problem Name | Difficulty |
| ------- | ------- |
| [0402-remove-k-digits](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0402-remove-k-digits/) | Medium |
| [0503-next-greater-element-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0503-next-greater-element-ii/) | Medium |
| [0581-shortest-unsorted-continuous-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0581-shortest-unsorted-continuous-subarray/) | Medium |
| [0739-daily-temperatures](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0739-daily-temperatures/) | Medium |
| [2487-remove-nodes-from-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2487-remove-nodes-from-linked-list/) | Medium |
## Hash Table
| Problem Name | Difficulty |
| ------- | ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0003-longest-substring-without-repeating-characters/) | Medium |
| [0017-letter-combinations-of-a-phone-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0017-letter-combinations-of-a-phone-number/) | Medium |
| [0030-substring-with-concatenation-of-all-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0030-substring-with-concatenation-of-all-words/) | Hard |
| [0076-minimum-window-substring](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0076-minimum-window-substring/) | Hard |
| [0141-linked-list-cycle](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0141-linked-list-cycle/) | Easy |
| [0142-linked-list-cycle-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0142-linked-list-cycle-ii/) | Medium |
| [0202-happy-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0202-happy-number/) | Easy |
| [0347-top-k-frequent-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0347-top-k-frequent-elements/) | Medium |
| [0387-first-unique-character-in-a-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0387-first-unique-character-in-a-string/) | Easy |
| [0409-longest-palindrome](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0409-longest-palindrome/) | Easy |
| [0424-longest-repeating-character-replacement](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0424-longest-repeating-character-replacement/) | Medium |
| [0438-find-all-anagrams-in-a-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0438-find-all-anagrams-in-a-string/) | Medium |
| [0457-circular-array-loop](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0457-circular-array-loop/) | Medium |
| [0480-sliding-window-median](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0480-sliding-window-median/) | Hard |
| [0525-contiguous-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0525-contiguous-array/) | Medium |
| [0560-subarray-sum-equals-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0560-subarray-sum-equals-k/) | Medium |
| [0567-permutation-in-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0567-permutation-in-string/) | Medium |
| [0621-task-scheduler](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0621-task-scheduler/) | Medium |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0653-two-sum-iv-input-is-a-bst/) | Easy |
| [0692-top-k-frequent-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0692-top-k-frequent-words/) | Medium |
| [0767-reorganize-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0767-reorganize-string/) | Medium |
| [0904-fruit-into-baskets](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0904-fruit-into-baskets/) | Medium |
| [0974-subarray-sums-divisible-by-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0974-subarray-sums-divisible-by-k/) | Medium |
| [1189-maximum-number-of-balloons](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1189-maximum-number-of-balloons/) | Easy |
| [2897-apply-operations-on-array-to-maximize-sum-of-squares](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2897-apply-operations-on-array-to-maximize-sum-of-squares/) | Hard |
| [2913-subarrays-distinct-element-sum-of-squares-i](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2913-subarrays-distinct-element-sum-of-squares-i/) | Easy |
| [2916-subarrays-distinct-element-sum-of-squares-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2916-subarrays-distinct-element-sum-of-squares-ii/) | Hard |
| [3551-minimum-swaps-to-sort-by-digit-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/3551-minimum-swaps-to-sort-by-digit-sum/) | Medium |
## Floyd's Cycle Finding Algorithm
| Problem Name | Difficulty |
| ------- | ------- |
| [0141-linked-list-cycle](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0141-linked-list-cycle/) | Easy |
| [0142-linked-list-cycle-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0142-linked-list-cycle-ii/) | Medium |
| [0202-happy-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0202-happy-number/) | Easy |
| [0287-find-the-duplicate-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0287-find-the-duplicate-number/) | Medium |
| [0457-circular-array-loop](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0457-circular-array-loop/) | Medium |
## Math
| Problem Name | Difficulty |
| ------- | ------- |
| [0202-happy-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0202-happy-number/) | Easy |
| [0509-fibonacci-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0509-fibonacci-number/) | Easy |
| [0668-kth-smallest-number-in-multiplication-table](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0668-kth-smallest-number-in-multiplication-table/) | Hard |
| [0973-k-closest-points-to-origin](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0973-k-closest-points-to-origin/) | Medium |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1524-number-of-sub-arrays-with-odd-sum/) | Medium |
| [3723-maximize-sum-of-squares-of-digits](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/3723-maximize-sum-of-squares-of-digits/) | Medium |
## Bit Manipulation
| Problem Name | Difficulty |
| ------- | ------- |
| [0287-find-the-duplicate-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0287-find-the-duplicate-number/) | Medium |
| [2897-apply-operations-on-array-to-maximize-sum-of-squares](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2897-apply-operations-on-array-to-maximize-sum-of-squares/) | Hard |
## Pigeonhole Principle
| Problem Name | Difficulty |
| ------- | ------- |
| [0287-find-the-duplicate-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0287-find-the-duplicate-number/) | Medium |
## Recursion
| Problem Name | Difficulty |
| ------- | ------- |
| [0024-swap-nodes-in-pairs](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0024-swap-nodes-in-pairs/) | Medium |
| [0025-reverse-nodes-in-k-group](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0025-reverse-nodes-in-k-group/) | Hard |
| [0143-reorder-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0143-reorder-list/) | Medium |
| [0206-reverse-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0206-reverse-linked-list/) | Easy |
| [0234-palindrome-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0234-palindrome-linked-list/) | Easy |
| [0509-fibonacci-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0509-fibonacci-number/) | Easy |
| [2487-remove-nodes-from-linked-list](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2487-remove-nodes-from-linked-list/) | Medium |
## Divide and Conquer
| Problem Name | Difficulty |
| ------- | ------- |
| [0004-median-of-two-sorted-arrays](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0004-median-of-two-sorted-arrays/) | Hard |
| [0053-maximum-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0053-maximum-subarray/) | Medium |
| [0215-kth-largest-element-in-an-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0215-kth-largest-element-in-an-array/) | Medium |
| [0240-search-a-2d-matrix-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0240-search-a-2d-matrix-ii/) | Medium |
| [0327-count-of-range-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0327-count-of-range-sum/) | Hard |
| [0347-top-k-frequent-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0347-top-k-frequent-elements/) | Medium |
| [0918-maximum-sum-circular-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0918-maximum-sum-circular-subarray/) | Medium |
| [0973-k-closest-points-to-origin](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0973-k-closest-points-to-origin/) | Medium |
## Dynamic Programming
| Problem Name | Difficulty |
| ------- | ------- |
| [0022-generate-parentheses](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0022-generate-parentheses/) | Medium |
| [0053-maximum-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0053-maximum-subarray/) | Medium |
| [0131-palindrome-partitioning](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0131-palindrome-partitioning/) | Medium |
| [0152-maximum-product-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0152-maximum-product-subarray/) | Medium |
| [0410-split-array-largest-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0410-split-array-largest-sum/) | Hard |
| [0509-fibonacci-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0509-fibonacci-number/) | Easy |
| [0871-minimum-number-of-refueling-stops](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0871-minimum-number-of-refueling-stops/) | Hard |
| [0918-maximum-sum-circular-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0918-maximum-sum-circular-subarray/) | Medium |
| [1186-maximum-subarray-sum-with-one-deletion](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1186-maximum-subarray-sum-with-one-deletion/) | Medium |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1524-number-of-sub-arrays-with-odd-sum/) | Medium |
| [1749-maximum-absolute-sum-of-any-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1749-maximum-absolute-sum-of-any-subarray/) | Medium |
| [2911-minimum-changes-to-make-k-semi-palindromes](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2911-minimum-changes-to-make-k-semi-palindromes/) | Hard |
## Queue
| Problem Name | Difficulty |
| ------- | ------- |
| [0387-first-unique-character-in-a-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0387-first-unique-character-in-a-string/) | Easy |
| [0862-shortest-subarray-with-sum-at-least-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0862-shortest-subarray-with-sum-at-least-k/) | Hard |
| [0918-maximum-sum-circular-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0918-maximum-sum-circular-subarray/) | Medium |
## Monotonic Queue
| Problem Name | Difficulty |
| ------- | ------- |
| [0862-shortest-subarray-with-sum-at-least-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0862-shortest-subarray-with-sum-at-least-k/) | Hard |
| [0918-maximum-sum-circular-subarray](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0918-maximum-sum-circular-subarray/) | Medium |
## Heap (Priority Queue)
| Problem Name | Difficulty |
| ------- | ------- |
| [0215-kth-largest-element-in-an-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0215-kth-largest-element-in-an-array/) | Medium |
| [0295-find-median-from-data-stream](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0295-find-median-from-data-stream/) | Hard |
| [0347-top-k-frequent-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0347-top-k-frequent-elements/) | Medium |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0378-kth-smallest-element-in-a-sorted-matrix/) | Medium |
| [0480-sliding-window-median](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0480-sliding-window-median/) | Hard |
| [0502-ipo](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0502-ipo/) | Hard |
| [0621-task-scheduler](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0621-task-scheduler/) | Medium |
| [0630-course-schedule-iii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0630-course-schedule-iii/) | Hard |
| [0658-find-k-closest-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0658-find-k-closest-elements/) | Medium |
| [0692-top-k-frequent-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0692-top-k-frequent-words/) | Medium |
| [0767-reorganize-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0767-reorganize-string/) | Medium |
| [0862-shortest-subarray-with-sum-at-least-k](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0862-shortest-subarray-with-sum-at-least-k/) | Hard |
| [0871-minimum-number-of-refueling-stops](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0871-minimum-number-of-refueling-stops/) | Hard |
| [0973-k-closest-points-to-origin](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0973-k-closest-points-to-origin/) | Medium |
| [1046-last-stone-weight](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1046-last-stone-weight/) | Easy |
| [1337-the-k-weakest-rows-in-a-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1337-the-k-weakest-rows-in-a-matrix/) | Easy |
## Binary Indexed Tree
| Problem Name | Difficulty |
| ------- | ------- |
| [0327-count-of-range-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0327-count-of-range-sum/) | Hard |
| [2913-subarrays-distinct-element-sum-of-squares-i](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2913-subarrays-distinct-element-sum-of-squares-i/) | Easy |
| [2916-subarrays-distinct-element-sum-of-squares-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2916-subarrays-distinct-element-sum-of-squares-ii/) | Hard |
## Segment Tree
| Problem Name | Difficulty |
| ------- | ------- |
| [0327-count-of-range-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0327-count-of-range-sum/) | Hard |
| [2913-subarrays-distinct-element-sum-of-squares-i](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2913-subarrays-distinct-element-sum-of-squares-i/) | Easy |
| [2916-subarrays-distinct-element-sum-of-squares-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2916-subarrays-distinct-element-sum-of-squares-ii/) | Hard |
## Merge Sort
| Problem Name | Difficulty |
| ------- | ------- |
| [0327-count-of-range-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0327-count-of-range-sum/) | Hard |
## Ordered Set
| Problem Name | Difficulty |
| ------- | ------- |
| [0327-count-of-range-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0327-count-of-range-sum/) | Hard |
## Treap
| Problem Name | Difficulty |
| ------- | ------- |
| [0327-count-of-range-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0327-count-of-range-sum/) | Hard |
| [0480-sliding-window-median](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0480-sliding-window-median/) | Hard |
## Sweep Line
| Problem Name | Difficulty |
| ------- | ------- |
| [0986-interval-list-intersections](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0986-interval-list-intersections/) | Medium |
## Enumeration
| Problem Name | Difficulty |
| ------- | ------- |
| [2778-sum-of-squares-of-special-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/2778-sum-of-squares-of-special-elements/) | Easy |
## Bracket Sequences
| Problem Name | Difficulty |
| ------- | ------- |
| [0020-valid-parentheses](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0020-valid-parentheses/) | Easy |
| [0022-generate-parentheses](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0022-generate-parentheses/) | Medium |
## Counting
| Problem Name | Difficulty |
| ------- | ------- |
| [0347-top-k-frequent-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0347-top-k-frequent-elements/) | Medium |
| [0387-first-unique-character-in-a-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0387-first-unique-character-in-a-string/) | Easy |
| [0621-task-scheduler](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0621-task-scheduler/) | Medium |
| [0692-top-k-frequent-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0692-top-k-frequent-words/) | Medium |
| [0767-reorganize-string](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0767-reorganize-string/) | Medium |
| [1189-maximum-number-of-balloons](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1189-maximum-number-of-balloons/) | Easy |
## Ternary Search
| Problem Name | Difficulty |
| ------- | ------- |
| [0852-peak-index-in-a-mountain-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0852-peak-index-in-a-mountain-array/) | Medium |
## Matrix
| Problem Name | Difficulty |
| ------- | ------- |
| [0074-search-a-2d-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0074-search-a-2d-matrix/) | Medium |
| [0240-search-a-2d-matrix-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0240-search-a-2d-matrix-ii/) | Medium |
| [0378-kth-smallest-element-in-a-sorted-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0378-kth-smallest-element-in-a-sorted-matrix/) | Medium |
| [1337-the-k-weakest-rows-in-a-matrix](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/1337-the-k-weakest-rows-in-a-matrix/) | Easy |
## Quickselect
| Problem Name | Difficulty |
| ------- | ------- |
| [0215-kth-largest-element-in-an-array](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0215-kth-largest-element-in-an-array/) | Medium |
| [0347-top-k-frequent-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0347-top-k-frequent-elements/) | Medium |
| [0973-k-closest-points-to-origin](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0973-k-closest-points-to-origin/) | Medium |
## Bucket Sort
| Problem Name | Difficulty |
| ------- | ------- |
| [0347-top-k-frequent-elements](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0347-top-k-frequent-elements/) | Medium |
| [0692-top-k-frequent-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0692-top-k-frequent-words/) | Medium |
## Trie
| Problem Name | Difficulty |
| ------- | ------- |
| [0692-top-k-frequent-words](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0692-top-k-frequent-words/) | Medium |
## Geometry
| Problem Name | Difficulty |
| ------- | ------- |
| [0973-k-closest-points-to-origin](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0973-k-closest-points-to-origin/) | Medium |
## K-D Tree
| Problem Name | Difficulty |
| ------- | ------- |
| [0973-k-closest-points-to-origin](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0973-k-closest-points-to-origin/) | Medium |
## Design
| Problem Name | Difficulty |
| ------- | ------- |
| [0295-find-median-from-data-stream](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0295-find-median-from-data-stream/) | Hard |
## Data Stream
| Problem Name | Difficulty |
| ------- | ------- |
| [0295-find-median-from-data-stream](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0295-find-median-from-data-stream/) | Hard |
## Memoization
| Problem Name | Difficulty |
| ------- | ------- |
| [0509-fibonacci-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0509-fibonacci-number/) | Easy |
## Backtracking
| Problem Name | Difficulty |
| ------- | ------- |
| [0017-letter-combinations-of-a-phone-number](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0017-letter-combinations-of-a-phone-number/) | Medium |
| [0022-generate-parentheses](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0022-generate-parentheses/) | Medium |
| [0039-combination-sum](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0039-combination-sum/) | Medium |
| [0046-permutations](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0046-permutations/) | Medium |
| [0131-palindrome-partitioning](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0131-palindrome-partitioning/) | Medium |
## Tree
| Problem Name | Difficulty |
| ------- | ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0094-binary-tree-inorder-traversal/) | Easy |
| [0101-symmetric-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0101-symmetric-tree/) | Easy |
| [0102-binary-tree-level-order-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0102-binary-tree-level-order-traversal/) | Medium |
| [0104-maximum-depth-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0104-maximum-depth-of-binary-tree/) | Easy |
| [0107-binary-tree-level-order-traversal-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0107-binary-tree-level-order-traversal-ii/) | Medium |
| [0111-minimum-depth-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0111-minimum-depth-of-binary-tree/) | Easy |
| [0144-binary-tree-preorder-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0144-binary-tree-preorder-traversal/) | Easy |
| [0226-invert-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0226-invert-binary-tree/) | Easy |
| [0230-kth-smallest-element-in-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0230-kth-smallest-element-in-a-bst/) | Medium |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0235-lowest-common-ancestor-of-a-binary-search-tree/) | Medium |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0236-lowest-common-ancestor-of-a-binary-tree/) | Medium |
| [0543-diameter-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0543-diameter-of-binary-tree/) | Easy |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0653-two-sum-iv-input-is-a-bst/) | Easy |
| [0700-search-in-a-binary-search-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0700-search-in-a-binary-search-tree/) | Easy |
| [0951-flip-equivalent-binary-trees](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0951-flip-equivalent-binary-trees/) | Medium |
## Depth-First Search
| Problem Name | Difficulty |
| ------- | ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0094-binary-tree-inorder-traversal/) | Easy |
| [0101-symmetric-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0101-symmetric-tree/) | Easy |
| [0104-maximum-depth-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0104-maximum-depth-of-binary-tree/) | Easy |
| [0111-minimum-depth-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0111-minimum-depth-of-binary-tree/) | Easy |
| [0144-binary-tree-preorder-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0144-binary-tree-preorder-traversal/) | Easy |
| [0226-invert-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0226-invert-binary-tree/) | Easy |
| [0230-kth-smallest-element-in-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0230-kth-smallest-element-in-a-bst/) | Medium |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0235-lowest-common-ancestor-of-a-binary-search-tree/) | Medium |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0236-lowest-common-ancestor-of-a-binary-tree/) | Medium |
| [0543-diameter-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0543-diameter-of-binary-tree/) | Easy |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0653-two-sum-iv-input-is-a-bst/) | Easy |
| [0951-flip-equivalent-binary-trees](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0951-flip-equivalent-binary-trees/) | Medium |
## Binary Tree
| Problem Name | Difficulty |
| ------- | ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0094-binary-tree-inorder-traversal/) | Easy |
| [0101-symmetric-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0101-symmetric-tree/) | Easy |
| [0102-binary-tree-level-order-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0102-binary-tree-level-order-traversal/) | Medium |
| [0104-maximum-depth-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0104-maximum-depth-of-binary-tree/) | Easy |
| [0107-binary-tree-level-order-traversal-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0107-binary-tree-level-order-traversal-ii/) | Medium |
| [0111-minimum-depth-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0111-minimum-depth-of-binary-tree/) | Easy |
| [0144-binary-tree-preorder-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0144-binary-tree-preorder-traversal/) | Easy |
| [0226-invert-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0226-invert-binary-tree/) | Easy |
| [0230-kth-smallest-element-in-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0230-kth-smallest-element-in-a-bst/) | Medium |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0235-lowest-common-ancestor-of-a-binary-search-tree/) | Medium |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0236-lowest-common-ancestor-of-a-binary-tree/) | Medium |
| [0543-diameter-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0543-diameter-of-binary-tree/) | Easy |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0653-two-sum-iv-input-is-a-bst/) | Easy |
| [0700-search-in-a-binary-search-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0700-search-in-a-binary-search-tree/) | Easy |
| [0951-flip-equivalent-binary-trees](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0951-flip-equivalent-binary-trees/) | Medium |
## Breadth-First Search
| Problem Name | Difficulty |
| ------- | ------- |
| [0101-symmetric-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0101-symmetric-tree/) | Easy |
| [0102-binary-tree-level-order-traversal](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0102-binary-tree-level-order-traversal/) | Medium |
| [0104-maximum-depth-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0104-maximum-depth-of-binary-tree/) | Easy |
| [0107-binary-tree-level-order-traversal-ii](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0107-binary-tree-level-order-traversal-ii/) | Medium |
| [0111-minimum-depth-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0111-minimum-depth-of-binary-tree/) | Easy |
| [0226-invert-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0226-invert-binary-tree/) | Easy |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0653-two-sum-iv-input-is-a-bst/) | Easy |
## Binary Lifting
| Problem Name | Difficulty |
| ------- | ------- |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0235-lowest-common-ancestor-of-a-binary-search-tree/) | Medium |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0236-lowest-common-ancestor-of-a-binary-tree/) | Medium |
## Lowest Common Ancestor
| Problem Name | Difficulty |
| ------- | ------- |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0235-lowest-common-ancestor-of-a-binary-search-tree/) | Medium |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0236-lowest-common-ancestor-of-a-binary-tree/) | Medium |
## Binary Search Tree
| Problem Name | Difficulty |
| ------- | ------- |
| [0230-kth-smallest-element-in-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0230-kth-smallest-element-in-a-bst/) | Medium |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0235-lowest-common-ancestor-of-a-binary-search-tree/) | Medium |
| [0653-two-sum-iv-input-is-a-bst](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0653-two-sum-iv-input-is-a-bst/) | Easy |
| [0700-search-in-a-binary-search-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0700-search-in-a-binary-search-tree/) | Easy |
## DP on Trees
| Problem Name | Difficulty |
| ------- | ------- |
| [0543-diameter-of-binary-tree](https://github.com/ArvindBuilds/DrGViswanathan-Challenge/tree/main/0543-diameter-of-binary-tree/) | Easy |
<!---LeetCode Topics End-->