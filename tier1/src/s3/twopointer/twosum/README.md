# Two Sum II · Pair Sum in Sorted Array

Với sorted array `numbers` và `target`, trả về **1-based indexes** của hai phần tử có tổng bằng target. Ví dụ: `[2, 7, 11, 15]`, target `9` → `[1, 2]`.

## 1. Naive — thử mọi cặp

Duyệt mọi `(i, j)` với `j > i`, kiểm tra `numbers[i] + numbers[j]`.

- Time: `O(n²)`
- Space: `O(1)`
- Bottleneck: một value bị kết hợp lại với quá nhiều value khác.

[Code: TwoSumNaiveSolution.java](TwoSumNaiveSolution.java)

## 2. Better — HashMap

Với mỗi `current`, tìm `complement = target - current` trong `Map<value, index>`.

- Time: `O(n)` average
- Space: `O(n)`

Đây là solution tốt cho **unsorted Two Sum**, nhưng chưa tận dụng sorting property. Xem [HashMap Two Sum ở Step 2](../../../s2/hashingpattern/map/TwoSumHashMap.java).

## 3. Optimal — Two Pointers

Đặt `left = 0`, `right = n - 1`.

- `sum < target` → tăng `left`: array sorted nên sum chỉ có thể tăng.
- `sum > target` → giảm `right`: array sorted nên sum chỉ có thể giảm.
- `sum == target` → trả `[left + 1, right + 1]`.

Mỗi lần di chuyển loại bỏ các pair không thể đạt target mà không bỏ sót đáp án.

- Time: `O(n)`
- Space: `O(1)`

[Code: TwoSumTwoPointers.java](TwoSumTwoPointers.java)

## Interview explanation

> “The brute-force solution checks every pair in O(n²). A hash map gives O(n) time but uses O(n) space. Since the input is sorted, I can move two pointers from both ends: if the sum is too small, I move left; if it is too large, I move right. This keeps O(n) time with O(1) extra space.”

Chạy `twoSumWithTrace(...)` để xem từng lần pointer di chuyển.
