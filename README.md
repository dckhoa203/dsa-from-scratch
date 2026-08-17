# DSA From Scratch

Lộ trình luyện Data Structures & Algorithms cho coding test và technical interview Backend Java. Mục tiêu không phải thuộc lời giải LeetCode, mà là tự suy ra lời giải từ **naive → optimal** và diễn đạt được quá trình đó.

Tham khảo: [15 LeetCode Patterns](https://blog.algomaster.io/p/15-leetcode-patterns).

## Nguyên tắc học

Mỗi bài đều đi theo một flow cố định:

1. **Naive / Brute force** — cách nghĩ tự nhiên, độ phức tạp và điểm nghẽn.
2. **Observation** — computation, lookup hoặc traversal nào đang bị lặp; property nào của input chưa được tận dụng.
3. **Better / optimal approach** — chọn pattern và data structure để loại bỏ phần việc dư thừa.
4. **Trade-off** — thời gian giảm bao nhiêu, bộ nhớ tăng bao nhiêu, và vì sao.
5. **Interview explanation** — trình bày được reasoning, không chỉ code được đáp án.

> Câu hỏi trung tâm khi được hỏi “Can you optimize it?” là: **Phần nào trong brute force đang làm thừa?**

Mỗi bài cần nêu rõ: **Approach → Bottleneck → Observation → Optimization → Trade-off → Why optimal**.

Ví dụ: `O(n²) check mọi pair` → nhận ra lookup lặp lại → `HashMap` → `O(n)` với `O(n)` extra space.

## Problem-solving framework

1. Làm rõ input, output và constraints.
2. Viết baseline: giải thế nào nếu performance chưa quan trọng?
3. Phân tích complexity và tìm repeated work.
4. Kiểm tra property của input: sorted, contiguous, duplicate, min/max, nearest, tree/graph hay repeated subproblem.
5. Map observation sang pattern: HashMap, two pointers, sliding window, prefix sum, heap, DFS/BFS, DP...
6. Tối ưu và giải thích trade-off.

## Lộ trình ưu tiên

| Tier | Trọng tâm | Mục tiêu |
| --- | --- | --- |
| 1 — phải rất chắc | Array/String; HashMap/HashSet; Two Pointers; Sliding Window; Prefix Sum; Binary Search; Stack/Queue; Linked List | Chiếm 60–65% thời gian; đây là core combat zone của interview Medium. |
| 2 — giải được Medium | Tree (DFS/BFS/recursion), Graph, Heap/Top K, Intervals, Backtracking | Chiếm 25–30% thời gian; luyện modeling và traversal. |
| 3 — học sau | Greedy, DSU, Topological Sort, Dijkstra, Trie, Bit Manipulation, advanced DP | Bổ sung khi nền tảng đã vững. |

Thứ tự khuyến nghị:

`Array/Hashing → Two Pointers → Sliding Window → Prefix Sum → Binary Search → Stack/Queue → Linked List → Tree → DFS/BFS → Heap/Intervals → Backtracking → DP`

DP được học gần cuối: hãy chắc Array, Hashing, Window và recursion trước khi đầu tư vào Knapsack, LCS, LIS hay Coin Change.

## Phạm vi series

- **Foundation:** Complexity, Array/String, Hash Table, Stack/Queue, Recursion.
- **Core patterns:** Prefix Sum, Two Pointers, Sliding Window, Fast/Slow, Linked List Reversal, Monotonic Stack, Heap, Intervals, Binary Search, Tree/DFS/BFS, Matrix Traversal, Backtracking, DP.
- **Interview extensions:** Greedy, DSU, Topological Sort, Shortest Path, Trie.

Ưu tiên giải thật chắc khoảng 50–70 bài chọn lọc theo pattern và có thể giải thích quá trình suy luận, thay vì submit nhiều bài nhưng không biết bắt đầu với biến thể mới.

## Bài hiện có

- [Tier 1 / Step 1 — Array + Hashing: Two Sum](tier1/src/s1/arrayhashing/twosum/README.md)
- [Tier 1 / Step 2 — Hashing Pattern: Set, Map, Frequency Map](tier1/src/s2/hashingpattern/README.md)
- [Tier 1 / Step 3 — Two Pointers](tier1/src/s3/twopointer/README.md)
