# Data-Structures-and-Algorithms-in-Java
This repository contains my solutions to various LeetCode problems, implemented in Java. Each solution is structured for clarity and efficiency, following best practices in Data Structures and Algorithms. The goal is to maintain a clean, organized collection of problem-solving code .

# 🚀 LeetCode Solutions in Java

This repository contains my solutions to **LeetCode problems**, written in **Java**.  
It serves as a structured archive of coding practice, interview preparation, and algorithmic problem‑solving.

---

## 📂 Repository Structure
- Each file corresponds to a specific LeetCode problem.
- File names follow the format:  
  `ProblemName.java` (e.g., `LongestSubstringWithoutRepeatingCharacters.java`)
- Solutions are implemented inside a `class Solution` as per LeetCode’s submission format.

---

## 🛠️ Languages & Tools
- **Java** (primary language)
- IDEs: VS Code / IntelliJ
- GitHub for version control and collaboration

---

## 🎯 Goals
- Build a clean and organized collection of solutions.
- Practice **Data Structures & Algorithms (DSA)** daily.
- Prepare for **technical interviews** with optimized solutions.
- Share knowledge with peers and the developer community.

---

## 📌 Example Solutions

### Longest Substring Without Repeating Characters
```java
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int left = 0, maxLen = 0;
        int[] index = new int[128];
        for (int right = 0; right < n; right++) {
            char c = s.charAt(right);
            left = Math.max(left, index[c]);
            maxLen = Math.max(maxLen, right - left + 1);
            index[c] = right + 1;
        }
        return maxLen;
    }
}


<!---LeetCode Topics Start-->
# LeetCode Topics
## Linked List
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0002-add-two-numbers) |
| [0019-remove-nth-node-from-end-of-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0019-remove-nth-node-from-end-of-list) |
| [0021-merge-two-sorted-lists](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0021-merge-two-sorted-lists) |
| [0023-merge-k-sorted-lists](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0023-merge-k-sorted-lists) |
| [0024-swap-nodes-in-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0024-swap-nodes-in-pairs) |
| [0025-reverse-nodes-in-k-group](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0025-reverse-nodes-in-k-group) |
| [0061-rotate-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0061-rotate-list) |
| [0082-remove-duplicates-from-sorted-list-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0082-remove-duplicates-from-sorted-list-ii) |
| [0083-remove-duplicates-from-sorted-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0083-remove-duplicates-from-sorted-list) |
| [0086-partition-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0086-partition-list) |
| [0092-reverse-linked-list-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0092-reverse-linked-list-ii) |
| [0109-convert-sorted-list-to-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0109-convert-sorted-list-to-binary-search-tree) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0116-populating-next-right-pointers-in-each-node](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0116-populating-next-right-pointers-in-each-node) |
| [0117-populating-next-right-pointers-in-each-node-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0117-populating-next-right-pointers-in-each-node-ii) |
| [0138-copy-list-with-random-pointer](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0138-copy-list-with-random-pointer) |
| [0141-linked-list-cycle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0141-linked-list-cycle) |
| [0142-linked-list-cycle-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0142-linked-list-cycle-ii) |
| [0143-reorder-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0143-reorder-list) |
| [0146-lru-cache](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0146-lru-cache) |
| [0147-insertion-sort-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0147-insertion-sort-list) |
| [0148-sort-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0148-sort-list) |
| [0160-intersection-of-two-linked-lists](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0160-intersection-of-two-linked-lists) |
| [0234-palindrome-linked-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0234-palindrome-linked-list) |
| [0237-delete-node-in-a-linked-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0237-delete-node-in-a-linked-list) |
| [2058-find-the-minimum-and-maximum-number-of-nodes-between-critical-points](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2058-find-the-minimum-and-maximum-number-of-nodes-between-critical-points) |
## Math
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0002-add-two-numbers) |
| [0007-reverse-integer](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0007-reverse-integer) |
| [0009-palindrome-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0009-palindrome-number) |
| [0012-integer-to-roman](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0012-integer-to-roman) |
| [0013-roman-to-integer](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0013-roman-to-integer) |
| [0029-divide-two-integers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0029-divide-two-integers) |
| [0043-multiply-strings](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0043-multiply-strings) |
| [0050-powx-n](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0050-powx-n) |
| [0060-permutation-sequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0060-permutation-sequence) |
| [0062-unique-paths](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0062-unique-paths) |
| [0066-plus-one](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0066-plus-one) |
| [0067-add-binary](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0067-add-binary) |
| [0070-climbing-stairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0070-climbing-stairs) |
| [0089-gray-code](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0089-gray-code) |
| [0096-unique-binary-search-trees](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0096-unique-binary-search-trees) |
| [0149-max-points-on-a-line](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0149-max-points-on-a-line) |
| [0150-evaluate-reverse-polish-notation](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0150-evaluate-reverse-polish-notation) |
| [0168-excel-sheet-column-title](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0168-excel-sheet-column-title) |
| [0171-excel-sheet-column-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0171-excel-sheet-column-number) |
| [0172-factorial-trailing-zeroes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0172-factorial-trailing-zeroes) |
| [0224-basic-calculator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0224-basic-calculator) |
| [0227-basic-calculator-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0227-basic-calculator-ii) |
| [0231-power-of-two](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0231-power-of-two) |
| [0233-number-of-digit-one](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0233-number-of-digit-one) |
| [0241-different-ways-to-add-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0241-different-ways-to-add-parentheses) |
| [0258-add-digits](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0258-add-digits) |
| [0263-ugly-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0263-ugly-number) |
| [0264-ugly-number-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0264-ugly-number-ii) |
| [0268-missing-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0268-missing-number) |
| [0279-perfect-squares](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0279-perfect-squares) |
| [0282-expression-add-operators](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0282-expression-add-operators) |
| [0292-nim-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0292-nim-game) |
| [0319-bulb-switcher](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0319-bulb-switcher) |
| [0486-predict-the-winner](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0486-predict-the-winner) |
| [0628-maximum-product-of-three-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0628-maximum-product-of-three-numbers) |
| [0672-bulb-switcher-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0672-bulb-switcher-ii) |
| [0877-stone-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0877-stone-game) |
| [1140-stone-game-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1140-stone-game-ii) |
| [1201-ugly-number-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1201-ugly-number-iii) |
| [1352-product-of-the-last-k-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1352-product-of-the-last-k-numbers) |
| [1406-stone-game-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1406-stone-game-iii) |
| [1510-stone-game-iv](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1510-stone-game-iv) |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1524-number-of-sub-arrays-with-odd-sum) |
| [1872-stone-game-viii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1872-stone-game-viii) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1979-find-greatest-common-divisor-of-array) |
| [2029-stone-game-ix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2029-stone-game-ix) |
| [3014-minimum-number-of-pushes-to-type-word-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3014-minimum-number-of-pushes-to-type-word-i) |
| [3116-kth-smallest-amount-with-single-denomination-combination](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3116-kth-smallest-amount-with-single-denomination-combination) |
| [3336-find-the-number-of-subsequences-with-equal-gcd](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3336-find-the-number-of-subsequences-with-equal-gcd) |
| [3345-smallest-divisible-digit-product-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3345-smallest-divisible-digit-product-i) |
| [3360-stone-removal-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3360-stone-removal-game) |
| [3411-maximum-subarray-with-equal-products](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3411-maximum-subarray-with-equal-products) |
| [3513-number-of-unique-xor-triplets-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3513-number-of-unique-xor-triplets-i) |
| [3514-number-of-unique-xor-triplets-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3514-number-of-unique-xor-triplets-ii) |
| [3518-smallest-palindromic-rearrangement-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3518-smallest-palindromic-rearrangement-ii) |
| [3536-maximum-product-of-two-digits](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3536-maximum-product-of-two-digits) |
| [3658-gcd-of-odd-and-even-sums](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3658-gcd-of-odd-and-even-sums) |
| [3700-number-of-zigzag-arrays-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3700-number-of-zigzag-arrays-ii) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3756-concatenate-non-zero-digits-and-multiply-by-sum-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3756-concatenate-non-zero-digits-and-multiply-by-sum-ii) |
| [3789-minimum-cost-to-acquire-required-items](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3789-minimum-cost-to-acquire-required-items) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3867-sum-of-gcd-of-formed-pairs) |
| [3875-construct-uniform-parity-array-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3875-construct-uniform-parity-array-i) |
| [3876-construct-uniform-parity-array-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3876-construct-uniform-parity-array-ii) |
| [3894-traffic-signal-color](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3894-traffic-signal-color) |
## Recursion
|  |
| ------- |
| [0002-add-two-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0002-add-two-numbers) |
| [0010-regular-expression-matching](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0010-regular-expression-matching) |
| [0021-merge-two-sorted-lists](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0021-merge-two-sorted-lists) |
| [0024-swap-nodes-in-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0024-swap-nodes-in-pairs) |
| [0025-reverse-nodes-in-k-group](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0025-reverse-nodes-in-k-group) |
| [0044-wildcard-matching](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0044-wildcard-matching) |
| [0050-powx-n](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0050-powx-n) |
| [0060-permutation-sequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0060-permutation-sequence) |
| [0143-reorder-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0143-reorder-list) |
| [0224-basic-calculator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0224-basic-calculator) |
| [0231-power-of-two](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0231-power-of-two) |
| [0233-number-of-digit-one](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0233-number-of-digit-one) |
| [0234-palindrome-linked-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0234-palindrome-linked-list) |
| [0241-different-ways-to-add-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0241-different-ways-to-add-parentheses) |
| [0486-predict-the-winner](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0486-predict-the-winner) |
## String
|  |
| ------- |
| [0006-zigzag-conversion](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0006-zigzag-conversion) |
| [0008-string-to-integer-atoi](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0008-string-to-integer-atoi) |
| [0010-regular-expression-matching](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0010-regular-expression-matching) |
| [0012-integer-to-roman](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0012-integer-to-roman) |
| [0013-roman-to-integer](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0013-roman-to-integer) |
| [0014-longest-common-prefix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0014-longest-common-prefix) |
| [0017-letter-combinations-of-a-phone-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0017-letter-combinations-of-a-phone-number) |
| [0020-valid-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0020-valid-parentheses) |
| [0022-generate-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0022-generate-parentheses) |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
| [0030-substring-with-concatenation-of-all-words](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0030-substring-with-concatenation-of-all-words) |
| [0032-longest-valid-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0032-longest-valid-parentheses) |
| [0038-count-and-say](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0038-count-and-say) |
| [0043-multiply-strings](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0043-multiply-strings) |
| [0044-wildcard-matching](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0044-wildcard-matching) |
| [0049-group-anagrams](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0049-group-anagrams) |
| [0058-length-of-last-word](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0058-length-of-last-word) |
| [0065-valid-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0065-valid-number) |
| [0067-add-binary](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0067-add-binary) |
| [0068-text-justification](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0068-text-justification) |
| [0071-simplify-path](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0071-simplify-path) |
| [0072-edit-distance](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0072-edit-distance) |
| [0076-minimum-window-substring](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0076-minimum-window-substring) |
| [0079-word-search](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0079-word-search) |
| [0087-scramble-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0087-scramble-string) |
| [0091-decode-ways](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0091-decode-ways) |
| [0093-restore-ip-addresses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0093-restore-ip-addresses) |
| [0097-interleaving-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0097-interleaving-string) |
| [0115-distinct-subsequences](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0115-distinct-subsequences) |
| [0125-valid-palindrome](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0125-valid-palindrome) |
| [0126-word-ladder-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0126-word-ladder-ii) |
| [0127-word-ladder](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0127-word-ladder) |
| [0131-palindrome-partitioning](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0131-palindrome-partitioning) |
| [0132-palindrome-partitioning-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0132-palindrome-partitioning-ii) |
| [0139-word-break](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0139-word-break) |
| [0140-word-break-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0140-word-break-ii) |
| [0151-reverse-words-in-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0151-reverse-words-in-a-string) |
| [0168-excel-sheet-column-title](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0168-excel-sheet-column-title) |
| [0171-excel-sheet-column-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0171-excel-sheet-column-number) |
| [0179-largest-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0179-largest-number) |
| [0211-design-add-and-search-words-data-structure](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0211-design-add-and-search-words-data-structure) |
| [0212-word-search-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0212-word-search-ii) |
| [0214-shortest-palindrome](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0214-shortest-palindrome) |
| [0224-basic-calculator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0224-basic-calculator) |
| [0227-basic-calculator-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0227-basic-calculator-ii) |
| [0241-different-ways-to-add-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0241-different-ways-to-add-parentheses) |
| [0242-valid-anagram](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0242-valid-anagram) |
| [0257-binary-tree-paths](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0257-binary-tree-paths) |
| [0282-expression-add-operators](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0282-expression-add-operators) |
| [0290-word-pattern](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0290-word-pattern) |
| [0297-serialize-and-deserialize-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0297-serialize-and-deserialize-binary-tree) |
| [0299-bulls-and-cows](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0299-bulls-and-cows) |
| [0301-remove-invalid-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0301-remove-invalid-parentheses) |
| [0940-distinct-subsequences-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0940-distinct-subsequences-ii) |
| [1189-maximum-number-of-balloons](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1189-maximum-number-of-balloons) |
| [1202-smallest-string-with-swaps](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1202-smallest-string-with-swaps) |
| [1796-second-largest-digit-in-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1796-second-largest-digit-in-a-string) |
| [1844-replace-all-digits-with-characters](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1844-replace-all-digits-with-characters) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [2053-kth-distinct-string-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2053-kth-distinct-string-in-an-array) |
| [2060-check-if-an-original-string-exists-given-two-encoded-strings](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2060-check-if-an-original-string-exists-given-two-encoded-strings) |
| [2086-minimum-number-of-food-buckets-to-feed-the-hamsters](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2086-minimum-number-of-food-buckets-to-feed-the-hamsters) |
| [2124-check-if-all-as-appears-before-all-bs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2124-check-if-all-as-appears-before-all-bs) |
| [2213-longest-substring-of-one-repeating-character](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2213-longest-substring-of-one-repeating-character) |
| [2243-calculate-digit-sum-of-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2243-calculate-digit-sum-of-a-string) |
| [2262-total-appeal-of-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2262-total-appeal-of-a-string) |
| [2301-match-substring-after-replacement](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2301-match-substring-after-replacement) |
| [2904-shortest-and-lexicographically-smallest-beautiful-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2904-shortest-and-lexicographically-smallest-beautiful-string) |
| [2911-minimum-changes-to-make-k-semi-palindromes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2911-minimum-changes-to-make-k-semi-palindromes) |
| [2914-minimum-number-of-changes-to-make-binary-string-beautiful](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2914-minimum-number-of-changes-to-make-binary-string-beautiful) |
| [3014-minimum-number-of-pushes-to-type-word-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3014-minimum-number-of-pushes-to-type-word-i) |
| [3090-maximum-length-substring-with-two-occurrences](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3090-maximum-length-substring-with-two-occurrences) |
| [3302-find-the-lexicographically-smallest-valid-sequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3302-find-the-lexicographically-smallest-valid-sequence) |
| [3331-find-subtree-sizes-after-changes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3331-find-subtree-sizes-after-changes) |
| [3517-smallest-palindromic-rearrangement-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3517-smallest-palindromic-rearrangement-i) |
| [3518-smallest-palindromic-rearrangement-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3518-smallest-palindromic-rearrangement-ii) |
| [3545-minimum-deletions-for-at-most-k-distinct-characters](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3545-minimum-deletions-for-at-most-k-distinct-characters) |
| [3561-resulting-string-after-adjacent-removals](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3561-resulting-string-after-adjacent-removals) |
| [3720-lexicographically-smallest-permutation-greater-than-target](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3720-lexicographically-smallest-permutation-greater-than-target) |
| [3756-concatenate-non-zero-digits-and-multiply-by-sum-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3756-concatenate-non-zero-digits-and-multiply-by-sum-ii) |
| [3884-first-matching-character-from-both-ends](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3884-first-matching-character-from-both-ends) |
| [3894-traffic-signal-color](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3894-traffic-signal-color) |
| [3983-subsequence-after-one-replacement](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3983-subsequence-after-one-replacement) |
## Hash Table
|  |
| ------- |
| [0012-integer-to-roman](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0012-integer-to-roman) |
| [0013-roman-to-integer](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0013-roman-to-integer) |
| [0017-letter-combinations-of-a-phone-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0017-letter-combinations-of-a-phone-number) |
| [0030-substring-with-concatenation-of-all-words](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0030-substring-with-concatenation-of-all-words) |
| [0036-valid-sudoku](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0036-valid-sudoku) |
| [0037-sudoku-solver](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0037-sudoku-solver) |
| [0041-first-missing-positive](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0041-first-missing-positive) |
| [0049-group-anagrams](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0049-group-anagrams) |
| [0073-set-matrix-zeroes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0073-set-matrix-zeroes) |
| [0076-minimum-window-substring](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0076-minimum-window-substring) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0126-word-ladder-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0126-word-ladder-ii) |
| [0127-word-ladder](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0127-word-ladder) |
| [0128-longest-consecutive-sequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0128-longest-consecutive-sequence) |
| [0133-clone-graph](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0133-clone-graph) |
| [0138-copy-list-with-random-pointer](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0138-copy-list-with-random-pointer) |
| [0139-word-break](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0139-word-break) |
| [0140-word-break-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0140-word-break-ii) |
| [0141-linked-list-cycle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0141-linked-list-cycle) |
| [0142-linked-list-cycle-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0142-linked-list-cycle-ii) |
| [0146-lru-cache](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0146-lru-cache) |
| [0149-max-points-on-a-line](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0149-max-points-on-a-line) |
| [0160-intersection-of-two-linked-lists](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0160-intersection-of-two-linked-lists) |
| [0169-majority-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0169-majority-element) |
| [0217-contains-duplicate](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0217-contains-duplicate) |
| [0219-contains-duplicate-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0219-contains-duplicate-ii) |
| [0229-majority-element-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0229-majority-element-ii) |
| [0242-valid-anagram](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0242-valid-anagram) |
| [0264-ugly-number-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0264-ugly-number-ii) |
| [0268-missing-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0268-missing-number) |
| [0290-word-pattern](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0290-word-pattern) |
| [0299-bulls-and-cows](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0299-bulls-and-cows) |
| [1189-maximum-number-of-balloons](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1189-maximum-number-of-balloons) |
| [1202-smallest-string-with-swaps](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1202-smallest-string-with-swaps) |
| [1331-rank-transform-of-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1331-rank-transform-of-an-array) |
| [1357-apply-discount-every-n-orders](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1357-apply-discount-every-n-orders) |
| [1386-cinema-seat-allocation](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1386-cinema-seat-allocation) |
| [1796-second-largest-digit-in-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1796-second-largest-digit-in-a-string) |
| [2053-kth-distinct-string-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2053-kth-distinct-string-in-an-array) |
| [2262-total-appeal-of-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2262-total-appeal-of-a-string) |
| [2295-replace-elements-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2295-replace-elements-in-an-array) |
| [2301-match-substring-after-replacement](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2301-match-substring-after-replacement) |
| [2958-length-of-longest-subarray-with-at-most-k-frequency](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2958-length-of-longest-subarray-with-at-most-k-frequency) |
| [2996-smallest-missing-integer-greater-than-sequential-prefix-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2996-smallest-missing-integer-greater-than-sequential-prefix-sum) |
| [3090-maximum-length-substring-with-two-occurrences](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3090-maximum-length-substring-with-two-occurrences) |
| [3331-find-subtree-sizes-after-changes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3331-find-subtree-sizes-after-changes) |
| [3471-find-the-largest-almost-missing-integer](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3471-find-the-largest-almost-missing-integer) |
| [3518-smallest-palindromic-rearrangement-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3518-smallest-palindromic-rearrangement-ii) |
| [3532-path-existence-queries-in-a-graph-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3532-path-existence-queries-in-a-graph-i) |
| [3545-minimum-deletions-for-at-most-k-distinct-characters](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3545-minimum-deletions-for-at-most-k-distinct-characters) |
| [3568-minimum-moves-to-clean-the-classroom](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3568-minimum-moves-to-clean-the-classroom) |
| [3718-smallest-missing-multiple-of-k](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3718-smallest-missing-multiple-of-k) |
| [3720-lexicographically-smallest-permutation-greater-than-target](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3720-lexicographically-smallest-permutation-greater-than-target) |
| [3731-find-missing-elements](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3731-find-missing-elements) |
| [3739-count-subarrays-with-majority-element-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3739-count-subarrays-with-majority-element-ii) |
| [3741-minimum-distance-between-three-equal-elements-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3741-minimum-distance-between-three-equal-elements-ii) |
| [3842-toggle-light-bulbs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3842-toggle-light-bulbs) |
| [3934-smallest-unique-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3934-smallest-unique-subarray) |
## Counting
|  |
| ------- |
| [0169-majority-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0169-majority-element) |
| [0229-majority-element-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0229-majority-element-ii) |
| [0299-bulls-and-cows](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0299-bulls-and-cows) |
| [1189-maximum-number-of-balloons](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1189-maximum-number-of-balloons) |
| [2029-stone-game-ix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2029-stone-game-ix) |
| [2053-kth-distinct-string-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2053-kth-distinct-string-in-an-array) |
| [3518-smallest-palindromic-rearrangement-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3518-smallest-palindromic-rearrangement-ii) |
| [3545-minimum-deletions-for-at-most-k-distinct-characters](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3545-minimum-deletions-for-at-most-k-distinct-characters) |
| [3720-lexicographically-smallest-permutation-greater-than-target](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3720-lexicographically-smallest-permutation-greater-than-target) |
## Dynamic Programming
|  |
| ------- |
| [0010-regular-expression-matching](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0010-regular-expression-matching) |
| [0022-generate-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0022-generate-parentheses) |
| [0032-longest-valid-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0032-longest-valid-parentheses) |
| [0044-wildcard-matching](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0044-wildcard-matching) |
| [0045-jump-game-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0045-jump-game-ii) |
| [0053-maximum-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0053-maximum-subarray) |
| [0055-jump-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0055-jump-game) |
| [0062-unique-paths](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0062-unique-paths) |
| [0063-unique-paths-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0063-unique-paths-ii) |
| [0064-minimum-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0064-minimum-path-sum) |
| [0070-climbing-stairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0070-climbing-stairs) |
| [0072-edit-distance](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0072-edit-distance) |
| [0085-maximal-rectangle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0085-maximal-rectangle) |
| [0087-scramble-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0087-scramble-string) |
| [0091-decode-ways](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0091-decode-ways) |
| [0095-unique-binary-search-trees-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0095-unique-binary-search-trees-ii) |
| [0096-unique-binary-search-trees](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0096-unique-binary-search-trees) |
| [0097-interleaving-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0097-interleaving-string) |
| [0115-distinct-subsequences](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0115-distinct-subsequences) |
| [0118-pascals-triangle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0118-pascals-triangle) |
| [0120-triangle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0120-triangle) |
| [0121-best-time-to-buy-and-sell-stock](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0121-best-time-to-buy-and-sell-stock) |
| [0122-best-time-to-buy-and-sell-stock-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0122-best-time-to-buy-and-sell-stock-ii) |
| [0123-best-time-to-buy-and-sell-stock-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0123-best-time-to-buy-and-sell-stock-iii) |
| [0124-binary-tree-maximum-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0124-binary-tree-maximum-path-sum) |
| [0131-palindrome-partitioning](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0131-palindrome-partitioning) |
| [0132-palindrome-partitioning-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0132-palindrome-partitioning-ii) |
| [0139-word-break](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0139-word-break) |
| [0140-word-break-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0140-word-break-ii) |
| [0152-maximum-product-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0152-maximum-product-subarray) |
| [0174-dungeon-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0174-dungeon-game) |
| [0213-house-robber-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0213-house-robber-ii) |
| [0221-maximal-square](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0221-maximal-square) |
| [0233-number-of-digit-one](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0233-number-of-digit-one) |
| [0241-different-ways-to-add-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0241-different-ways-to-add-parentheses) |
| [0264-ugly-number-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0264-ugly-number-ii) |
| [0279-perfect-squares](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0279-perfect-squares) |
| [0300-longest-increasing-subsequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0300-longest-increasing-subsequence) |
| [0486-predict-the-winner](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0486-predict-the-winner) |
| [0877-stone-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0877-stone-game) |
| [0940-distinct-subsequences-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0940-distinct-subsequences-ii) |
| [1140-stone-game-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1140-stone-game-ii) |
| [1406-stone-game-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1406-stone-game-iii) |
| [1510-stone-game-iv](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1510-stone-game-iv) |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1524-number-of-sub-arrays-with-odd-sum) |
| [1872-stone-game-viii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1872-stone-game-viii) |
| [2060-check-if-an-original-string-exists-given-two-encoded-strings](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2060-check-if-an-original-string-exists-given-two-encoded-strings) |
| [2086-minimum-number-of-food-buckets-to-feed-the-hamsters](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2086-minimum-number-of-food-buckets-to-feed-the-hamsters) |
| [2088-count-fertile-pyramids-in-a-land](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2088-count-fertile-pyramids-in-a-land) |
| [2262-total-appeal-of-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2262-total-appeal-of-a-string) |
| [2911-minimum-changes-to-make-k-semi-palindromes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2911-minimum-changes-to-make-k-semi-palindromes) |
| [3041-maximize-consecutive-elements-in-an-array-after-modification](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3041-maximize-consecutive-elements-in-an-array-after-modification) |
| [3302-find-the-lexicographically-smallest-valid-sequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3302-find-the-lexicographically-smallest-valid-sequence) |
| [3336-find-the-number-of-subsequences-with-equal-gcd](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3336-find-the-number-of-subsequences-with-equal-gcd) |
| [3500-minimum-cost-to-divide-array-into-subarrays](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3500-minimum-cost-to-divide-array-into-subarrays) |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
| [3693-climbing-stairs-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3693-climbing-stairs-ii) |
| [3699-number-of-zigzag-arrays-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3699-number-of-zigzag-arrays-i) |
| [3700-number-of-zigzag-arrays-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3700-number-of-zigzag-arrays-ii) |
| [3738-longest-non-decreasing-subarray-after-replacing-at-most-one-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3738-longest-non-decreasing-subarray-after-replacing-at-most-one-element) |
| [3946-maximum-number-of-items-from-sale-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3946-maximum-number-of-items-from-sale-i) |
## Array
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0011-container-with-most-water) |
| [0014-longest-common-prefix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0014-longest-common-prefix) |
| [0015-3sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0016-3sum-closest) |
| [0018-4sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0018-4sum) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0027-remove-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0027-remove-element) |
| [0031-next-permutation](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0031-next-permutation) |
| [0035-search-insert-position](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0035-search-insert-position) |
| [0036-valid-sudoku](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0036-valid-sudoku) |
| [0037-sudoku-solver](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0037-sudoku-solver) |
| [0039-combination-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0039-combination-sum) |
| [0040-combination-sum-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0040-combination-sum-ii) |
| [0041-first-missing-positive](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0041-first-missing-positive) |
| [0045-jump-game-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0045-jump-game-ii) |
| [0046-permutations](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0046-permutations) |
| [0047-permutations-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0047-permutations-ii) |
| [0049-group-anagrams](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0049-group-anagrams) |
| [0051-n-queens](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0051-n-queens) |
| [0053-maximum-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0053-maximum-subarray) |
| [0054-spiral-matrix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0054-spiral-matrix) |
| [0055-jump-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0055-jump-game) |
| [0056-merge-intervals](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0056-merge-intervals) |
| [0057-insert-interval](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0057-insert-interval) |
| [0063-unique-paths-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0063-unique-paths-ii) |
| [0064-minimum-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0064-minimum-path-sum) |
| [0066-plus-one](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0066-plus-one) |
| [0068-text-justification](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0068-text-justification) |
| [0073-set-matrix-zeroes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0073-set-matrix-zeroes) |
| [0075-sort-colors](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0075-sort-colors) |
| [0079-word-search](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0079-word-search) |
| [0080-remove-duplicates-from-sorted-array-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0080-remove-duplicates-from-sorted-array-ii) |
| [0081-search-in-rotated-sorted-array-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0081-search-in-rotated-sorted-array-ii) |
| [0084-largest-rectangle-in-histogram](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0084-largest-rectangle-in-histogram) |
| [0085-maximal-rectangle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0085-maximal-rectangle) |
| [0088-merge-sorted-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0088-merge-sorted-array) |
| [0090-subsets-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0090-subsets-ii) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0118-pascals-triangle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0118-pascals-triangle) |
| [0120-triangle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0120-triangle) |
| [0121-best-time-to-buy-and-sell-stock](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0121-best-time-to-buy-and-sell-stock) |
| [0122-best-time-to-buy-and-sell-stock-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0122-best-time-to-buy-and-sell-stock-ii) |
| [0123-best-time-to-buy-and-sell-stock-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0123-best-time-to-buy-and-sell-stock-iii) |
| [0128-longest-consecutive-sequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0128-longest-consecutive-sequence) |
| [0130-surrounded-regions](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0130-surrounded-regions) |
| [0134-gas-station](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0134-gas-station) |
| [0135-candy](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0135-candy) |
| [0136-single-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0136-single-number) |
| [0137-single-number-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0137-single-number-ii) |
| [0139-word-break](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0139-word-break) |
| [0140-word-break-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0140-word-break-ii) |
| [0149-max-points-on-a-line](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0149-max-points-on-a-line) |
| [0150-evaluate-reverse-polish-notation](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0150-evaluate-reverse-polish-notation) |
| [0152-maximum-product-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0152-maximum-product-subarray) |
| [0153-find-minimum-in-rotated-sorted-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0153-find-minimum-in-rotated-sorted-array) |
| [0154-find-minimum-in-rotated-sorted-array-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0154-find-minimum-in-rotated-sorted-array-ii) |
| [0162-find-peak-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0162-find-peak-element) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0169-majority-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0169-majority-element) |
| [0174-dungeon-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0174-dungeon-game) |
| [0179-largest-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0179-largest-number) |
| [0212-word-search-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0212-word-search-ii) |
| [0213-house-robber-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0213-house-robber-ii) |
| [0215-kth-largest-element-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0215-kth-largest-element-in-an-array) |
| [0216-combination-sum-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0216-combination-sum-iii) |
| [0217-contains-duplicate](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0217-contains-duplicate) |
| [0218-the-skyline-problem](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0218-the-skyline-problem) |
| [0219-contains-duplicate-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0219-contains-duplicate-ii) |
| [0220-contains-duplicate-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0220-contains-duplicate-iii) |
| [0221-maximal-square](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0221-maximal-square) |
| [0228-summary-ranges](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0228-summary-ranges) |
| [0229-majority-element-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0229-majority-element-ii) |
| [0238-product-of-array-except-self](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0238-product-of-array-except-self) |
| [0239-sliding-window-maximum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0239-sliding-window-maximum) |
| [0260-single-number-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0260-single-number-iii) |
| [0268-missing-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0268-missing-number) |
| [0274-h-index](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0274-h-index) |
| [0275-h-index-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0275-h-index-ii) |
| [0283-move-zeroes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0283-move-zeroes) |
| [0284-peeking-iterator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0284-peeking-iterator) |
| [0287-find-the-duplicate-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0287-find-the-duplicate-number) |
| [0289-game-of-life](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0289-game-of-life) |
| [0300-longest-increasing-subsequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0300-longest-increasing-subsequence) |
| [0303-range-sum-query-immutable](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0303-range-sum-query-immutable) |
| [0304-range-sum-query-2d-immutable](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0304-range-sum-query-2d-immutable) |
| [0486-predict-the-winner](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0486-predict-the-winner) |
| [0628-maximum-product-of-three-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0628-maximum-product-of-three-numbers) |
| [0877-stone-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0877-stone-game) |
| [1140-stone-game-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1140-stone-game-ii) |
| [1202-smallest-string-with-swaps](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1202-smallest-string-with-swaps) |
| [1331-rank-transform-of-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1331-rank-transform-of-an-array) |
| [1352-product-of-the-last-k-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1352-product-of-the-last-k-numbers) |
| [1357-apply-discount-every-n-orders](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1357-apply-discount-every-n-orders) |
| [1386-cinema-seat-allocation](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1386-cinema-seat-allocation) |
| [1406-stone-game-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1406-stone-game-iii) |
| [1464-maximum-product-of-two-elements-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1464-maximum-product-of-two-elements-in-an-array) |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1524-number-of-sub-arrays-with-odd-sum) |
| [1606-find-servers-that-handled-most-number-of-requests](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1606-find-servers-that-handled-most-number-of-requests) |
| [1872-stone-game-viii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1872-stone-game-viii) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1979-find-greatest-common-divisor-of-array) |
| [1992-find-all-groups-of-farmland](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1992-find-all-groups-of-farmland) |
| [2029-stone-game-ix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2029-stone-game-ix) |
| [2053-kth-distinct-string-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2053-kth-distinct-string-in-an-array) |
| [2088-count-fertile-pyramids-in-a-land](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2088-count-fertile-pyramids-in-a-land) |
| [2097-valid-arrangement-of-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2097-valid-arrangement-of-pairs) |
| [2104-sum-of-subarray-ranges](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2104-sum-of-subarray-ranges) |
| [2213-longest-substring-of-one-repeating-character](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2213-longest-substring-of-one-repeating-character) |
| [2256-minimum-average-difference](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2256-minimum-average-difference) |
| [2295-replace-elements-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2295-replace-elements-in-an-array) |
| [2301-match-substring-after-replacement](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2301-match-substring-after-replacement) |
| [2567-minimum-score-by-changing-two-elements](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2567-minimum-score-by-changing-two-elements) |
| [2958-length-of-longest-subarray-with-at-most-k-frequency](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2958-length-of-longest-subarray-with-at-most-k-frequency) |
| [2996-smallest-missing-integer-greater-than-sequential-prefix-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2996-smallest-missing-integer-greater-than-sequential-prefix-sum) |
| [3041-maximize-consecutive-elements-in-an-array-after-modification](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3041-maximize-consecutive-elements-in-an-array-after-modification) |
| [3069-distribute-elements-into-two-arrays-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3069-distribute-elements-into-two-arrays-i) |
| [3105-longest-strictly-increasing-or-strictly-decreasing-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3105-longest-strictly-increasing-or-strictly-decreasing-subarray) |
| [3116-kth-smallest-amount-with-single-denomination-combination](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3116-kth-smallest-amount-with-single-denomination-combination) |
| [3331-find-subtree-sizes-after-changes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3331-find-subtree-sizes-after-changes) |
| [3336-find-the-number-of-subsequences-with-equal-gcd](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3336-find-the-number-of-subsequences-with-equal-gcd) |
| [3364-minimum-positive-sum-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3364-minimum-positive-sum-subarray) |
| [3411-maximum-subarray-with-equal-products](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3411-maximum-subarray-with-equal-products) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
| [3471-find-the-largest-almost-missing-integer](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3471-find-the-largest-almost-missing-integer) |
| [3500-minimum-cost-to-divide-array-into-subarrays](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3500-minimum-cost-to-divide-array-into-subarrays) |
| [3513-number-of-unique-xor-triplets-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3513-number-of-unique-xor-triplets-i) |
| [3514-number-of-unique-xor-triplets-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3514-number-of-unique-xor-triplets-ii) |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
| [3532-path-existence-queries-in-a-graph-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3532-path-existence-queries-in-a-graph-i) |
| [3568-minimum-moves-to-clean-the-classroom](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3568-minimum-moves-to-clean-the-classroom) |
| [3693-climbing-stairs-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3693-climbing-stairs-ii) |
| [3702-longest-subsequence-with-non-zero-bitwise-xor](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3702-longest-subsequence-with-non-zero-bitwise-xor) |
| [3718-smallest-missing-multiple-of-k](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3718-smallest-missing-multiple-of-k) |
| [3731-find-missing-elements](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3731-find-missing-elements) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3738-longest-non-decreasing-subarray-after-replacing-at-most-one-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3738-longest-non-decreasing-subarray-after-replacing-at-most-one-element) |
| [3739-count-subarrays-with-majority-element-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3739-count-subarrays-with-majority-element-ii) |
| [3741-minimum-distance-between-three-equal-elements-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3741-minimum-distance-between-three-equal-elements-ii) |
| [3842-toggle-light-bulbs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3842-toggle-light-bulbs) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3867-sum-of-gcd-of-formed-pairs) |
| [3872-longest-arithmetic-sequence-after-changing-at-most-one-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3872-longest-arithmetic-sequence-after-changing-at-most-one-element) |
| [3875-construct-uniform-parity-array-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3875-construct-uniform-parity-array-i) |
| [3876-construct-uniform-parity-array-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3876-construct-uniform-parity-array-ii) |
| [3934-smallest-unique-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3934-smallest-unique-subarray) |
| [3946-maximum-number-of-items-from-sale-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3946-maximum-number-of-items-from-sale-i) |
| [3947-maximum-number-of-items-from-sale-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3947-maximum-number-of-items-from-sale-ii) |
| [3964-minimum-lights-to-illuminate-a-road](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3964-minimum-lights-to-illuminate-a-road) |
## Two Pointers
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0011-container-with-most-water) |
| [0015-3sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0016-3sum-closest) |
| [0018-4sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0018-4sum) |
| [0019-remove-nth-node-from-end-of-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0019-remove-nth-node-from-end-of-list) |
| [0026-remove-duplicates-from-sorted-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0026-remove-duplicates-from-sorted-array) |
| [0027-remove-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0027-remove-element) |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
| [0031-next-permutation](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0031-next-permutation) |
| [0061-rotate-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0061-rotate-list) |
| [0075-sort-colors](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0075-sort-colors) |
| [0080-remove-duplicates-from-sorted-array-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0080-remove-duplicates-from-sorted-array-ii) |
| [0082-remove-duplicates-from-sorted-list-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0082-remove-duplicates-from-sorted-list-ii) |
| [0086-partition-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0086-partition-list) |
| [0088-merge-sorted-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0088-merge-sorted-array) |
| [0125-valid-palindrome](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0125-valid-palindrome) |
| [0141-linked-list-cycle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0141-linked-list-cycle) |
| [0142-linked-list-cycle-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0142-linked-list-cycle-ii) |
| [0143-reorder-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0143-reorder-list) |
| [0148-sort-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0148-sort-list) |
| [0151-reverse-words-in-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0151-reverse-words-in-a-string) |
| [0160-intersection-of-two-linked-lists](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0160-intersection-of-two-linked-lists) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0234-palindrome-linked-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0234-palindrome-linked-list) |
| [0283-move-zeroes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0283-move-zeroes) |
| [0287-find-the-duplicate-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0287-find-the-duplicate-number) |
| [0295-find-median-from-data-stream](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0295-find-median-from-data-stream) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [2911-minimum-changes-to-make-k-semi-palindromes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2911-minimum-changes-to-make-k-semi-palindromes) |
| [3302-find-the-lexicographically-smallest-valid-sequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3302-find-the-lexicographically-smallest-valid-sequence) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3867-sum-of-gcd-of-formed-pairs) |
| [3884-first-matching-character-from-both-ends](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3884-first-matching-character-from-both-ends) |
| [3983-subsequence-after-one-replacement](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3983-subsequence-after-one-replacement) |
## Greedy
|  |
| ------- |
| [0011-container-with-most-water](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0011-container-with-most-water) |
| [0044-wildcard-matching](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0044-wildcard-matching) |
| [0045-jump-game-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0045-jump-game-ii) |
| [0055-jump-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0055-jump-game) |
| [0122-best-time-to-buy-and-sell-stock-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0122-best-time-to-buy-and-sell-stock-ii) |
| [0134-gas-station](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0134-gas-station) |
| [0135-candy](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0135-candy) |
| [0179-largest-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0179-largest-number) |
| [1386-cinema-seat-allocation](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1386-cinema-seat-allocation) |
| [2029-stone-game-ix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2029-stone-game-ix) |
| [2086-minimum-number-of-food-buckets-to-feed-the-hamsters](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2086-minimum-number-of-food-buckets-to-feed-the-hamsters) |
| [2567-minimum-score-by-changing-two-elements](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2567-minimum-score-by-changing-two-elements) |
| [3014-minimum-number-of-pushes-to-type-word-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3014-minimum-number-of-pushes-to-type-word-i) |
| [3302-find-the-lexicographically-smallest-valid-sequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3302-find-the-lexicographically-smallest-valid-sequence) |
| [3545-minimum-deletions-for-at-most-k-distinct-characters](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3545-minimum-deletions-for-at-most-k-distinct-characters) |
| [3720-lexicographically-smallest-permutation-greater-than-target](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3720-lexicographically-smallest-permutation-greater-than-target) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3789-minimum-cost-to-acquire-required-items](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3789-minimum-cost-to-acquire-required-items) |
| [3946-maximum-number-of-items-from-sale-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3946-maximum-number-of-items-from-sale-i) |
| [3947-maximum-number-of-items-from-sale-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3947-maximum-number-of-items-from-sale-ii) |
## Trie
|  |
| ------- |
| [0014-longest-common-prefix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0014-longest-common-prefix) |
| [0139-word-break](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0139-word-break) |
| [0140-word-break-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0140-word-break-ii) |
| [0211-design-add-and-search-words-data-structure](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0211-design-add-and-search-words-data-structure) |
| [0212-word-search-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0212-word-search-ii) |
## Sorting
|  |
| ------- |
| [0015-3sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0015-3sum) |
| [0016-3sum-closest](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0016-3sum-closest) |
| [0018-4sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0018-4sum) |
| [0047-permutations-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0047-permutations-ii) |
| [0049-group-anagrams](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0049-group-anagrams) |
| [0056-merge-intervals](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0056-merge-intervals) |
| [0075-sort-colors](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0075-sort-colors) |
| [0088-merge-sorted-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0088-merge-sorted-array) |
| [0147-insertion-sort-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0147-insertion-sort-list) |
| [0148-sort-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0148-sort-list) |
| [0169-majority-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0169-majority-element) |
| [0179-largest-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0179-largest-number) |
| [0215-kth-largest-element-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0215-kth-largest-element-in-an-array) |
| [0217-contains-duplicate](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0217-contains-duplicate) |
| [0218-the-skyline-problem](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0218-the-skyline-problem) |
| [0220-contains-duplicate-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0220-contains-duplicate-iii) |
| [0229-majority-element-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0229-majority-element-ii) |
| [0242-valid-anagram](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0242-valid-anagram) |
| [0268-missing-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0268-missing-number) |
| [0274-h-index](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0274-h-index) |
| [0295-find-median-from-data-stream](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0295-find-median-from-data-stream) |
| [0628-maximum-product-of-three-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0628-maximum-product-of-three-numbers) |
| [1202-smallest-string-with-swaps](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1202-smallest-string-with-swaps) |
| [1331-rank-transform-of-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1331-rank-transform-of-an-array) |
| [1464-maximum-product-of-two-elements-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1464-maximum-product-of-two-elements-in-an-array) |
| [2567-minimum-score-by-changing-two-elements](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2567-minimum-score-by-changing-two-elements) |
| [2996-smallest-missing-integer-greater-than-sequential-prefix-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2996-smallest-missing-integer-greater-than-sequential-prefix-sum) |
| [3041-maximize-consecutive-elements-in-an-array-after-modification](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3041-maximize-consecutive-elements-in-an-array-after-modification) |
| [3517-smallest-palindromic-rearrangement-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3517-smallest-palindromic-rearrangement-i) |
| [3536-maximum-product-of-two-digits](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3536-maximum-product-of-two-digits) |
| [3545-minimum-deletions-for-at-most-k-distinct-characters](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3545-minimum-deletions-for-at-most-k-distinct-characters) |
| [3731-find-missing-elements](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3731-find-missing-elements) |
| [3732-maximum-product-of-three-elements-after-one-replacement](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3732-maximum-product-of-three-elements-after-one-replacement) |
| [3842-toggle-light-bulbs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3842-toggle-light-bulbs) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3867-sum-of-gcd-of-formed-pairs) |
| [3947-maximum-number-of-items-from-sale-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3947-maximum-number-of-items-from-sale-ii) |
## Backtracking
|  |
| ------- |
| [0017-letter-combinations-of-a-phone-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0017-letter-combinations-of-a-phone-number) |
| [0022-generate-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0022-generate-parentheses) |
| [0037-sudoku-solver](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0037-sudoku-solver) |
| [0039-combination-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0039-combination-sum) |
| [0040-combination-sum-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0040-combination-sum-ii) |
| [0046-permutations](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0046-permutations) |
| [0047-permutations-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0047-permutations-ii) |
| [0051-n-queens](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0051-n-queens) |
| [0052-n-queens-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0052-n-queens-ii) |
| [0077-combinations](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0077-combinations) |
| [0079-word-search](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0079-word-search) |
| [0089-gray-code](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0089-gray-code) |
| [0090-subsets-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0090-subsets-ii) |
| [0093-restore-ip-addresses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0093-restore-ip-addresses) |
| [0095-unique-binary-search-trees-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0095-unique-binary-search-trees-ii) |
| [0113-path-sum-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0113-path-sum-ii) |
| [0126-word-ladder-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0126-word-ladder-ii) |
| [0131-palindrome-partitioning](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0131-palindrome-partitioning) |
| [0140-word-break-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0140-word-break-ii) |
| [0212-word-search-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0212-word-search-ii) |
| [0216-combination-sum-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0216-combination-sum-iii) |
| [0257-binary-tree-paths](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0257-binary-tree-paths) |
| [0282-expression-add-operators](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0282-expression-add-operators) |
| [0301-remove-invalid-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0301-remove-invalid-parentheses) |
## Prefix Sum
|  |
| ------- |
| [0238-product-of-array-except-self](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0238-product-of-array-except-self) |
| [0303-range-sum-query-immutable](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0303-range-sum-query-immutable) |
| [0304-range-sum-query-2d-immutable](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0304-range-sum-query-2d-immutable) |
| [1140-stone-game-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1140-stone-game-ii) |
| [1352-product-of-the-last-k-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1352-product-of-the-last-k-numbers) |
| [1524-number-of-sub-arrays-with-odd-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1524-number-of-sub-arrays-with-odd-sum) |
| [1872-stone-game-viii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1872-stone-game-viii) |
| [2256-minimum-average-difference](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2256-minimum-average-difference) |
| [3364-minimum-positive-sum-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3364-minimum-positive-sum-subarray) |
| [3500-minimum-cost-to-divide-array-into-subarrays](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3500-minimum-cost-to-divide-array-into-subarrays) |
| [3699-number-of-zigzag-arrays-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3699-number-of-zigzag-arrays-i) |
| [3739-count-subarrays-with-majority-element-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3739-count-subarrays-with-majority-element-ii) |
| [3756-concatenate-non-zero-digits-and-multiply-by-sum-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3756-concatenate-non-zero-digits-and-multiply-by-sum-ii) |
| [3964-minimum-lights-to-illuminate-a-road](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3964-minimum-lights-to-illuminate-a-road) |
## Stack
|  |
| ------- |
| [0020-valid-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0020-valid-parentheses) |
| [0032-longest-valid-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0032-longest-valid-parentheses) |
| [0071-simplify-path](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0071-simplify-path) |
| [0084-largest-rectangle-in-histogram](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0084-largest-rectangle-in-histogram) |
| [0085-maximal-rectangle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0085-maximal-rectangle) |
| [0094-binary-tree-inorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0094-binary-tree-inorder-traversal) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0143-reorder-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0143-reorder-list) |
| [0144-binary-tree-preorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0144-binary-tree-preorder-traversal) |
| [0145-binary-tree-postorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0145-binary-tree-postorder-traversal) |
| [0150-evaluate-reverse-polish-notation](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0150-evaluate-reverse-polish-notation) |
| [0155-min-stack](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0155-min-stack) |
| [0173-binary-search-tree-iterator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0173-binary-search-tree-iterator) |
| [0224-basic-calculator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0224-basic-calculator) |
| [0225-implement-stack-using-queues](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0225-implement-stack-using-queues) |
| [0227-basic-calculator-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0227-basic-calculator-ii) |
| [0232-implement-queue-using-stacks](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0232-implement-queue-using-stacks) |
| [0234-palindrome-linked-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0234-palindrome-linked-list) |
| [2104-sum-of-subarray-ranges](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2104-sum-of-subarray-ranges) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
| [3561-resulting-string-after-adjacent-removals](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3561-resulting-string-after-adjacent-removals) |
## Divide and Conquer
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0023-merge-k-sorted-lists) |
| [0053-maximum-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0053-maximum-subarray) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0109-convert-sorted-list-to-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0109-convert-sorted-list-to-binary-search-tree) |
| [0148-sort-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0148-sort-list) |
| [0169-majority-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0169-majority-element) |
| [0190-reverse-bits](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0190-reverse-bits) |
| [0191-number-of-1-bits](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0191-number-of-1-bits) |
| [0215-kth-largest-element-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0215-kth-largest-element-in-an-array) |
| [0218-the-skyline-problem](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0218-the-skyline-problem) |
| [3739-count-subarrays-with-majority-element-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3739-count-subarrays-with-majority-element-ii) |
## Heap (Priority Queue)
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0023-merge-k-sorted-lists) |
| [0215-kth-largest-element-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0215-kth-largest-element-in-an-array) |
| [0218-the-skyline-problem](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0218-the-skyline-problem) |
| [0239-sliding-window-maximum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0239-sliding-window-maximum) |
| [0264-ugly-number-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0264-ugly-number-ii) |
| [0295-find-median-from-data-stream](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0295-find-median-from-data-stream) |
| [1464-maximum-product-of-two-elements-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1464-maximum-product-of-two-elements-in-an-array) |
| [1606-find-servers-that-handled-most-number-of-requests](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1606-find-servers-that-handled-most-number-of-requests) |
| [3947-maximum-number-of-items-from-sale-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3947-maximum-number-of-items-from-sale-ii) |
## Merge Sort
|  |
| ------- |
| [0023-merge-k-sorted-lists](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0023-merge-k-sorted-lists) |
| [0148-sort-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0148-sort-list) |
| [3739-count-subarrays-with-majority-element-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3739-count-subarrays-with-majority-element-ii) |
## String Matching
|  |
| ------- |
| [0028-find-the-index-of-the-first-occurrence-in-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0028-find-the-index-of-the-first-occurrence-in-a-string) |
| [0214-shortest-palindrome](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0214-shortest-palindrome) |
| [2301-match-substring-after-replacement](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2301-match-substring-after-replacement) |
## Bit Manipulation
|  |
| ------- |
| [0029-divide-two-integers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0029-divide-two-integers) |
| [0067-add-binary](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0067-add-binary) |
| [0089-gray-code](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0089-gray-code) |
| [0090-subsets-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0090-subsets-ii) |
| [0136-single-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0136-single-number) |
| [0137-single-number-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0137-single-number-ii) |
| [0190-reverse-bits](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0190-reverse-bits) |
| [0191-number-of-1-bits](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0191-number-of-1-bits) |
| [0222-count-complete-tree-nodes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0222-count-complete-tree-nodes) |
| [0231-power-of-two](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0231-power-of-two) |
| [0260-single-number-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0260-single-number-iii) |
| [0268-missing-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0268-missing-number) |
| [0287-find-the-duplicate-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0287-find-the-duplicate-number) |
| [0672-bulb-switcher-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0672-bulb-switcher-ii) |
| [1386-cinema-seat-allocation](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1386-cinema-seat-allocation) |
| [3116-kth-smallest-amount-with-single-denomination-combination](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3116-kth-smallest-amount-with-single-denomination-combination) |
| [3513-number-of-unique-xor-triplets-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3513-number-of-unique-xor-triplets-i) |
| [3514-number-of-unique-xor-triplets-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3514-number-of-unique-xor-triplets-ii) |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
| [3568-minimum-moves-to-clean-the-classroom](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3568-minimum-moves-to-clean-the-classroom) |
| [3702-longest-subsequence-with-non-zero-bitwise-xor](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3702-longest-subsequence-with-non-zero-bitwise-xor) |
## Sliding Window
|  |
| ------- |
| [0030-substring-with-concatenation-of-all-words](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0030-substring-with-concatenation-of-all-words) |
| [0076-minimum-window-substring](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0076-minimum-window-substring) |
| [0219-contains-duplicate-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0219-contains-duplicate-ii) |
| [0220-contains-duplicate-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0220-contains-duplicate-iii) |
| [0239-sliding-window-maximum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0239-sliding-window-maximum) |
| [2904-shortest-and-lexicographically-smallest-beautiful-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2904-shortest-and-lexicographically-smallest-beautiful-string) |
| [2958-length-of-longest-subarray-with-at-most-k-frequency](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2958-length-of-longest-subarray-with-at-most-k-frequency) |
| [3090-maximum-length-substring-with-two-occurrences](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3090-maximum-length-substring-with-two-occurrences) |
| [3364-minimum-positive-sum-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3364-minimum-positive-sum-subarray) |
| [3411-maximum-subarray-with-equal-products](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3411-maximum-subarray-with-equal-products) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Binary Search
|  |
| ------- |
| [0035-search-insert-position](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0035-search-insert-position) |
| [0081-search-in-rotated-sorted-array-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0081-search-in-rotated-sorted-array-ii) |
| [0153-find-minimum-in-rotated-sorted-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0153-find-minimum-in-rotated-sorted-array) |
| [0154-find-minimum-in-rotated-sorted-array-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0154-find-minimum-in-rotated-sorted-array-ii) |
| [0162-find-peak-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0162-find-peak-element) |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0167-two-sum-ii-input-array-is-sorted) |
| [0222-count-complete-tree-nodes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0222-count-complete-tree-nodes) |
| [0268-missing-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0268-missing-number) |
| [0275-h-index-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0275-h-index-ii) |
| [0278-first-bad-version](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0278-first-bad-version) |
| [0287-find-the-duplicate-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0287-find-the-duplicate-number) |
| [0300-longest-increasing-subsequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0300-longest-increasing-subsequence) |
| [1201-ugly-number-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1201-ugly-number-iii) |
| [3116-kth-smallest-amount-with-single-denomination-combination](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3116-kth-smallest-amount-with-single-denomination-combination) |
| [3532-path-existence-queries-in-a-graph-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3532-path-existence-queries-in-a-graph-i) |
| [3934-smallest-unique-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3934-smallest-unique-subarray) |
## Matrix
|  |
| ------- |
| [0036-valid-sudoku](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0036-valid-sudoku) |
| [0037-sudoku-solver](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0037-sudoku-solver) |
| [0054-spiral-matrix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0054-spiral-matrix) |
| [0063-unique-paths-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0063-unique-paths-ii) |
| [0064-minimum-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0064-minimum-path-sum) |
| [0073-set-matrix-zeroes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0073-set-matrix-zeroes) |
| [0079-word-search](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0079-word-search) |
| [0085-maximal-rectangle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0085-maximal-rectangle) |
| [0130-surrounded-regions](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0130-surrounded-regions) |
| [0174-dungeon-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0174-dungeon-game) |
| [0212-word-search-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0212-word-search-ii) |
| [0221-maximal-square](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0221-maximal-square) |
| [0289-game-of-life](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0289-game-of-life) |
| [0304-range-sum-query-2d-immutable](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0304-range-sum-query-2d-immutable) |
| [1992-find-all-groups-of-farmland](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1992-find-all-groups-of-farmland) |
| [2088-count-fertile-pyramids-in-a-land](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2088-count-fertile-pyramids-in-a-land) |
| [3568-minimum-moves-to-clean-the-classroom](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3568-minimum-moves-to-clean-the-classroom) |
## Simulation
|  |
| ------- |
| [0043-multiply-strings](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0043-multiply-strings) |
| [0054-spiral-matrix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0054-spiral-matrix) |
| [0067-add-binary](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0067-add-binary) |
| [0068-text-justification](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0068-text-justification) |
| [0258-add-digits](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0258-add-digits) |
| [0289-game-of-life](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0289-game-of-life) |
| [1606-find-servers-that-handled-most-number-of-requests](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1606-find-servers-that-handled-most-number-of-requests) |
| [2243-calculate-digit-sum-of-a-string](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2243-calculate-digit-sum-of-a-string) |
| [2295-replace-elements-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2295-replace-elements-in-an-array) |
| [3069-distribute-elements-into-two-arrays-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3069-distribute-elements-into-two-arrays-i) |
| [3360-stone-removal-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3360-stone-removal-game) |
| [3561-resulting-string-after-adjacent-removals](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3561-resulting-string-after-adjacent-removals) |
| [3842-toggle-light-bulbs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3842-toggle-light-bulbs) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3867-sum-of-gcd-of-formed-pairs) |
| [3894-traffic-signal-color](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3894-traffic-signal-color) |
## Segment Tree
|  |
| ------- |
| [0218-the-skyline-problem](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0218-the-skyline-problem) |
| [2213-longest-substring-of-one-repeating-character](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2213-longest-substring-of-one-repeating-character) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
| [3739-count-subarrays-with-majority-element-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3739-count-subarrays-with-majority-element-ii) |
## Combinatorics
|  |
| ------- |
| [0062-unique-paths](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0062-unique-paths) |
| [1201-ugly-number-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1201-ugly-number-iii) |
| [3116-kth-smallest-amount-with-single-denomination-combination](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3116-kth-smallest-amount-with-single-denomination-combination) |
| [3518-smallest-palindromic-rearrangement-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3518-smallest-palindromic-rearrangement-ii) |
## Union-Find
|  |
| ------- |
| [0128-longest-consecutive-sequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0128-longest-consecutive-sequence) |
| [0130-surrounded-regions](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0130-surrounded-regions) |
| [1202-smallest-string-with-swaps](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1202-smallest-string-with-swaps) |
| [2076-process-restricted-friend-requests](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2076-process-restricted-friend-requests) |
| [2685-count-the-number-of-complete-components](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2685-count-the-number-of-complete-components) |
| [3532-path-existence-queries-in-a-graph-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3532-path-existence-queries-in-a-graph-i) |
## Graph Theory
|  |
| ------- |
| [0133-clone-graph](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0133-clone-graph) |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1791-find-center-of-star-graph](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1791-find-center-of-star-graph) |
| [2076-process-restricted-friend-requests](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2076-process-restricted-friend-requests) |
| [2097-valid-arrangement-of-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2097-valid-arrangement-of-pairs) |
| [2685-count-the-number-of-complete-components](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2685-count-the-number-of-complete-components) |
| [3310-remove-methods-from-project](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3310-remove-methods-from-project) |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
| [3532-path-existence-queries-in-a-graph-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3532-path-existence-queries-in-a-graph-i) |
## Depth-First Search
|  |
| ------- |
| [0079-word-search](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0079-word-search) |
| [0094-binary-tree-inorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0094-binary-tree-inorder-traversal) |
| [0098-validate-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0098-validate-binary-search-tree) |
| [0099-recover-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0099-recover-binary-search-tree) |
| [0100-same-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0101-symmetric-tree) |
| [0104-maximum-depth-of-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0104-maximum-depth-of-binary-tree) |
| [0110-balanced-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0110-balanced-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0112-path-sum) |
| [0113-path-sum-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0113-path-sum-ii) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0116-populating-next-right-pointers-in-each-node](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0116-populating-next-right-pointers-in-each-node) |
| [0117-populating-next-right-pointers-in-each-node-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0117-populating-next-right-pointers-in-each-node-ii) |
| [0124-binary-tree-maximum-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0124-binary-tree-maximum-path-sum) |
| [0129-sum-root-to-leaf-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0129-sum-root-to-leaf-numbers) |
| [0130-surrounded-regions](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0130-surrounded-regions) |
| [0133-clone-graph](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0133-clone-graph) |
| [0144-binary-tree-preorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0144-binary-tree-preorder-traversal) |
| [0145-binary-tree-postorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0145-binary-tree-postorder-traversal) |
| [0211-design-add-and-search-words-data-structure](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0211-design-add-and-search-words-data-structure) |
| [0226-invert-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0257-binary-tree-paths](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0257-binary-tree-paths) |
| [0297-serialize-and-deserialize-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0297-serialize-and-deserialize-binary-tree) |
| [0672-bulb-switcher-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0672-bulb-switcher-ii) |
| [1202-smallest-string-with-swaps](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1202-smallest-string-with-swaps) |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1992-find-all-groups-of-farmland](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1992-find-all-groups-of-farmland) |
| [2097-valid-arrangement-of-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2097-valid-arrangement-of-pairs) |
| [2685-count-the-number-of-complete-components](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2685-count-the-number-of-complete-components) |
| [3310-remove-methods-from-project](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3310-remove-methods-from-project) |
| [3331-find-subtree-sizes-after-changes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3331-find-subtree-sizes-after-changes) |
## Breadth-First Search
|  |
| ------- |
| [0100-same-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0104-maximum-depth-of-binary-tree) |
| [0107-binary-tree-level-order-traversal-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0107-binary-tree-level-order-traversal-ii) |
| [0111-minimum-depth-of-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0112-path-sum) |
| [0116-populating-next-right-pointers-in-each-node](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0116-populating-next-right-pointers-in-each-node) |
| [0117-populating-next-right-pointers-in-each-node-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0117-populating-next-right-pointers-in-each-node-ii) |
| [0126-word-ladder-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0126-word-ladder-ii) |
| [0127-word-ladder](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0127-word-ladder) |
| [0130-surrounded-regions](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0130-surrounded-regions) |
| [0133-clone-graph](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0133-clone-graph) |
| [0226-invert-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0226-invert-binary-tree) |
| [0279-perfect-squares](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0279-perfect-squares) |
| [0297-serialize-and-deserialize-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0297-serialize-and-deserialize-binary-tree) |
| [0301-remove-invalid-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0301-remove-invalid-parentheses) |
| [0672-bulb-switcher-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0672-bulb-switcher-ii) |
| [1202-smallest-string-with-swaps](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1202-smallest-string-with-swaps) |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1992-find-all-groups-of-farmland](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1992-find-all-groups-of-farmland) |
| [2685-count-the-number-of-complete-components](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2685-count-the-number-of-complete-components) |
| [3310-remove-methods-from-project](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3310-remove-methods-from-project) |
| [3568-minimum-moves-to-clean-the-classroom](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3568-minimum-moves-to-clean-the-classroom) |
## Enumeration
|  |
| ------- |
| [1291-sequential-digits](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1291-sequential-digits) |
| [3345-smallest-divisible-digit-product-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3345-smallest-divisible-digit-product-i) |
| [3411-maximum-subarray-with-equal-products](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3411-maximum-subarray-with-equal-products) |
| [3514-number-of-unique-xor-triplets-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3514-number-of-unique-xor-triplets-ii) |
| [3720-lexicographically-smallest-permutation-greater-than-target](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3720-lexicographically-smallest-permutation-greater-than-target) |
| [3872-longest-arithmetic-sequence-after-changing-at-most-one-element](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3872-longest-arithmetic-sequence-after-changing-at-most-one-element) |
## Number Theory
|  |
| ------- |
| [0258-add-digits](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0258-add-digits) |
| [1201-ugly-number-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1201-ugly-number-iii) |
| [1979-find-greatest-common-divisor-of-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1979-find-greatest-common-divisor-of-array) |
| [3116-kth-smallest-amount-with-single-denomination-combination](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3116-kth-smallest-amount-with-single-denomination-combination) |
| [3336-find-the-number-of-subsequences-with-equal-gcd](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3336-find-the-number-of-subsequences-with-equal-gcd) |
| [3411-maximum-subarray-with-equal-products](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3411-maximum-subarray-with-equal-products) |
| [3658-gcd-of-odd-and-even-sums](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3658-gcd-of-odd-and-even-sums) |
| [3867-sum-of-gcd-of-formed-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3867-sum-of-gcd-of-formed-pairs) |
## Memoization
|  |
| ------- |
| [0070-climbing-stairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0070-climbing-stairs) |
| [0139-word-break](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0139-word-break) |
| [0140-word-break-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0140-word-break-ii) |
| [0241-different-ways-to-add-parentheses](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0241-different-ways-to-add-parentheses) |
## Monotonic Stack
|  |
| ------- |
| [0084-largest-rectangle-in-histogram](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0084-largest-rectangle-in-histogram) |
| [0085-maximal-rectangle](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0085-maximal-rectangle) |
| [2104-sum-of-subarray-ranges](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2104-sum-of-subarray-ranges) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Tree
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0094-binary-tree-inorder-traversal) |
| [0095-unique-binary-search-trees-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0095-unique-binary-search-trees-ii) |
| [0096-unique-binary-search-trees](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0096-unique-binary-search-trees) |
| [0098-validate-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0098-validate-binary-search-tree) |
| [0099-recover-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0099-recover-binary-search-tree) |
| [0100-same-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0104-maximum-depth-of-binary-tree) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0107-binary-tree-level-order-traversal-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0107-binary-tree-level-order-traversal-ii) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0109-convert-sorted-list-to-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0109-convert-sorted-list-to-binary-search-tree) |
| [0110-balanced-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0110-balanced-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0112-path-sum) |
| [0113-path-sum-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0113-path-sum-ii) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0116-populating-next-right-pointers-in-each-node](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0116-populating-next-right-pointers-in-each-node) |
| [0117-populating-next-right-pointers-in-each-node-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0117-populating-next-right-pointers-in-each-node-ii) |
| [0124-binary-tree-maximum-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0124-binary-tree-maximum-path-sum) |
| [0129-sum-root-to-leaf-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0129-sum-root-to-leaf-numbers) |
| [0144-binary-tree-preorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0144-binary-tree-preorder-traversal) |
| [0145-binary-tree-postorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0145-binary-tree-postorder-traversal) |
| [0173-binary-search-tree-iterator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0173-binary-search-tree-iterator) |
| [0222-count-complete-tree-nodes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0222-count-complete-tree-nodes) |
| [0226-invert-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0257-binary-tree-paths](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0257-binary-tree-paths) |
| [0297-serialize-and-deserialize-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0297-serialize-and-deserialize-binary-tree) |
| [3331-find-subtree-sizes-after-changes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3331-find-subtree-sizes-after-changes) |
## Binary Tree
|  |
| ------- |
| [0094-binary-tree-inorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0094-binary-tree-inorder-traversal) |
| [0095-unique-binary-search-trees-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0095-unique-binary-search-trees-ii) |
| [0096-unique-binary-search-trees](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0096-unique-binary-search-trees) |
| [0098-validate-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0098-validate-binary-search-tree) |
| [0099-recover-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0099-recover-binary-search-tree) |
| [0100-same-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0100-same-tree) |
| [0101-symmetric-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0101-symmetric-tree) |
| [0102-binary-tree-level-order-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0102-binary-tree-level-order-traversal) |
| [0103-binary-tree-zigzag-level-order-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0103-binary-tree-zigzag-level-order-traversal) |
| [0104-maximum-depth-of-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0104-maximum-depth-of-binary-tree) |
| [0105-construct-binary-tree-from-preorder-and-inorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0105-construct-binary-tree-from-preorder-and-inorder-traversal) |
| [0106-construct-binary-tree-from-inorder-and-postorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0106-construct-binary-tree-from-inorder-and-postorder-traversal) |
| [0107-binary-tree-level-order-traversal-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0107-binary-tree-level-order-traversal-ii) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0109-convert-sorted-list-to-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0109-convert-sorted-list-to-binary-search-tree) |
| [0110-balanced-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0110-balanced-binary-tree) |
| [0111-minimum-depth-of-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0111-minimum-depth-of-binary-tree) |
| [0112-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0112-path-sum) |
| [0113-path-sum-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0113-path-sum-ii) |
| [0114-flatten-binary-tree-to-linked-list](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0114-flatten-binary-tree-to-linked-list) |
| [0116-populating-next-right-pointers-in-each-node](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0116-populating-next-right-pointers-in-each-node) |
| [0117-populating-next-right-pointers-in-each-node-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0117-populating-next-right-pointers-in-each-node-ii) |
| [0124-binary-tree-maximum-path-sum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0124-binary-tree-maximum-path-sum) |
| [0129-sum-root-to-leaf-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0129-sum-root-to-leaf-numbers) |
| [0144-binary-tree-preorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0144-binary-tree-preorder-traversal) |
| [0145-binary-tree-postorder-traversal](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0145-binary-tree-postorder-traversal) |
| [0173-binary-search-tree-iterator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0173-binary-search-tree-iterator) |
| [0222-count-complete-tree-nodes](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0222-count-complete-tree-nodes) |
| [0226-invert-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0226-invert-binary-tree) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
| [0236-lowest-common-ancestor-of-a-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0236-lowest-common-ancestor-of-a-binary-tree) |
| [0257-binary-tree-paths](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0257-binary-tree-paths) |
| [0297-serialize-and-deserialize-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0297-serialize-and-deserialize-binary-tree) |
## Binary Search Tree
|  |
| ------- |
| [0095-unique-binary-search-trees-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0095-unique-binary-search-trees-ii) |
| [0096-unique-binary-search-trees](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0096-unique-binary-search-trees) |
| [0098-validate-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0098-validate-binary-search-tree) |
| [0099-recover-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0099-recover-binary-search-tree) |
| [0108-convert-sorted-array-to-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0108-convert-sorted-array-to-binary-search-tree) |
| [0109-convert-sorted-list-to-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0109-convert-sorted-list-to-binary-search-tree) |
| [0173-binary-search-tree-iterator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0173-binary-search-tree-iterator) |
| [0230-kth-smallest-element-in-a-bst](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0230-kth-smallest-element-in-a-bst) |
| [0235-lowest-common-ancestor-of-a-binary-search-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0235-lowest-common-ancestor-of-a-binary-search-tree) |
## Design
|  |
| ------- |
| [0146-lru-cache](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0146-lru-cache) |
| [0155-min-stack](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0155-min-stack) |
| [0173-binary-search-tree-iterator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0173-binary-search-tree-iterator) |
| [0211-design-add-and-search-words-data-structure](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0211-design-add-and-search-words-data-structure) |
| [0225-implement-stack-using-queues](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0225-implement-stack-using-queues) |
| [0232-implement-queue-using-stacks](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0232-implement-queue-using-stacks) |
| [0284-peeking-iterator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0284-peeking-iterator) |
| [0295-find-median-from-data-stream](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0295-find-median-from-data-stream) |
| [0297-serialize-and-deserialize-binary-tree](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0297-serialize-and-deserialize-binary-tree) |
| [0303-range-sum-query-immutable](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0303-range-sum-query-immutable) |
| [0304-range-sum-query-2d-immutable](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0304-range-sum-query-2d-immutable) |
| [1352-product-of-the-last-k-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1352-product-of-the-last-k-numbers) |
| [1357-apply-discount-every-n-orders](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1357-apply-discount-every-n-orders) |
## Doubly-Linked List
|  |
| ------- |
| [0146-lru-cache](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0146-lru-cache) |
## Geometry
|  |
| ------- |
| [0149-max-points-on-a-line](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0149-max-points-on-a-line) |
## Counting Sort
|  |
| ------- |
| [0274-h-index](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0274-h-index) |
| [3517-smallest-palindromic-rearrangement-i](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3517-smallest-palindromic-rearrangement-i) |
## Iterator
|  |
| ------- |
| [0173-binary-search-tree-iterator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0173-binary-search-tree-iterator) |
| [0284-peeking-iterator](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0284-peeking-iterator) |
## Database
|  |
| ------- |
| [0175-combine-two-tables](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0175-combine-two-tables) |
| [0176-second-highest-salary](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0176-second-highest-salary) |
| [0177-nth-highest-salary](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0177-nth-highest-salary) |
## Game Theory
|  |
| ------- |
| [0292-nim-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0292-nim-game) |
| [0486-predict-the-winner](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0486-predict-the-winner) |
| [0877-stone-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0877-stone-game) |
| [1140-stone-game-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1140-stone-game-ii) |
| [1406-stone-game-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1406-stone-game-iii) |
| [1510-stone-game-iv](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1510-stone-game-iv) |
| [1872-stone-game-viii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1872-stone-game-viii) |
| [2029-stone-game-ix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2029-stone-game-ix) |
## Rolling Hash
|  |
| ------- |
| [0214-shortest-palindrome](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0214-shortest-palindrome) |
| [3934-smallest-unique-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3934-smallest-unique-subarray) |
## Hash Function
|  |
| ------- |
| [0214-shortest-palindrome](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0214-shortest-palindrome) |
| [3934-smallest-unique-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3934-smallest-unique-subarray) |
## Quickselect
|  |
| ------- |
| [0215-kth-largest-element-in-an-array](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0215-kth-largest-element-in-an-array) |
## Binary Indexed Tree
|  |
| ------- |
| [0218-the-skyline-problem](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0218-the-skyline-problem) |
## Sweep Line
|  |
| ------- |
| [0218-the-skyline-problem](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0218-the-skyline-problem) |
## Ordered Set
|  |
| ------- |
| [0218-the-skyline-problem](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0218-the-skyline-problem) |
| [0220-contains-duplicate-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0220-contains-duplicate-iii) |
| [1606-find-servers-that-handled-most-number-of-requests](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1606-find-servers-that-handled-most-number-of-requests) |
| [2213-longest-substring-of-one-repeating-character](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2213-longest-substring-of-one-repeating-character) |
## Bucket Sort
|  |
| ------- |
| [0220-contains-duplicate-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0220-contains-duplicate-iii) |
## Queue
|  |
| ------- |
| [0225-implement-stack-using-queues](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0225-implement-stack-using-queues) |
| [0232-implement-queue-using-stacks](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0232-implement-queue-using-stacks) |
| [0239-sliding-window-maximum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0239-sliding-window-maximum) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Monotonic Queue
|  |
| ------- |
| [0239-sliding-window-maximum](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0239-sliding-window-maximum) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Interactive
|  |
| ------- |
| [0278-first-bad-version](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0278-first-bad-version) |
## Pigeonhole Principle
|  |
| ------- |
| [0287-find-the-duplicate-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0287-find-the-duplicate-number) |
## Floyd's Cycle Finding Algorithm
|  |
| ------- |
| [0287-find-the-duplicate-number](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0287-find-the-duplicate-number) |
## Brainteaser
|  |
| ------- |
| [0292-nim-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0292-nim-game) |
| [0319-bulb-switcher](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0319-bulb-switcher) |
## Minimax
|  |
| ------- |
| [0292-nim-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0292-nim-game) |
| [1140-stone-game-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1140-stone-game-ii) |
| [1510-stone-game-iv](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1510-stone-game-iv) |
| [1872-stone-game-viii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1872-stone-game-viii) |
| [2029-stone-game-ix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2029-stone-game-ix) |
## Nim Game
|  |
| ------- |
| [0292-nim-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0292-nim-game) |
| [1510-stone-game-iv](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1510-stone-game-iv) |
| [2029-stone-game-ix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2029-stone-game-ix) |
## Impartial Game
|  |
| ------- |
| [0292-nim-game](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0292-nim-game) |
## Data Stream
|  |
| ------- |
| [0295-find-median-from-data-stream](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0295-find-median-from-data-stream) |
| [1352-product-of-the-last-k-numbers](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1352-product-of-the-last-k-numbers) |
## Zero-Sum Game
|  |
| ------- |
| [1140-stone-game-ii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1140-stone-game-ii) |
| [1510-stone-game-iv](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1510-stone-game-iv) |
| [1872-stone-game-viii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1872-stone-game-viii) |
| [2029-stone-game-ix](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2029-stone-game-ix) |
## Sprague–Grundy Theorem
|  |
| ------- |
| [1510-stone-game-iv](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1510-stone-game-iv) |
## Longest Increasing Subsequence
|  |
| ------- |
| [0300-longest-increasing-subsequence](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/0300-longest-increasing-subsequence) |
## Li Chao Tree
|  |
| ------- |
| [3500-minimum-cost-to-divide-array-into-subarrays](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3500-minimum-cost-to-divide-array-into-subarrays) |
## Eulerian Circuit
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2097-valid-arrangement-of-pairs) |
## Eulerian Path
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2097-valid-arrangement-of-pairs) |
## Semi-Eulerian Graph
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/2097-valid-arrangement-of-pairs) |
## Topological Sort
|  |
| ------- |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
## Directed Acyclic Graph
|  |
| ------- |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
## Least Common Multiple
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1201-ugly-number-iii) |
## Euclidean Algorithm
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1201-ugly-number-iii) |
## Greatest Common Divisor
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1201-ugly-number-iii) |
## Inclusion-Exclusion Principle
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/1201-ugly-number-iii) |
## Suffix Array
|  |
| ------- |
| [3934-smallest-unique-subarray](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3934-smallest-unique-subarray) |
## Bitmask
|  |
| ------- |
| [3530-maximum-profit-from-valid-topological-order-in-dag](https://github.com/shashwat-eternal/Data-Structures-and-Algorithms-in-Java/tree/master/3530-maximum-profit-from-valid-topological-order-in-dag) |
<!---LeetCode Topics End-->