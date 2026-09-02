# Fixed-Size Sliding Window · Maximum Sum

Tìm tổng lớn nhất của một subarray liên tiếp có đúng `k` phần tử.

Ví dụ: `nums = [2, 1, 5, 1, 3, 2]`, `k = 3` → `9`, từ window `[5, 1, 3]`.

## Evolution

| Approach | Ý tưởng | Time | Space |
| --- | --- | --- | --- |
| Brute force | Tính lại tổng cho từng window | `O(n × k)` | `O(1)` |
| Sliding window | Tổng mới = tổng cũ + incoming − outgoing | `O(n)` | `O(1)` |

```text
[2, 1, 5] = 8
   [1, 5, 1] = 8 - 2 + 1 = 7
      [5, 1, 3] = 7 - 1 + 3 = 9
```

Invariant: `windowSum` luôn là tổng của đúng `k` phần tử kết thúc tại `right`.

Input phải có `nums` không rỗng và `k` thuộc `[1, nums.length]`; input không hợp lệ ném `IllegalArgumentException`.

Code minh họa dùng `int` để tập trung vào sliding-window mechanics. Trong production, nếu tổng có thể vượt `Integer.MAX_VALUE` hoặc nhỏ hơn `Integer.MIN_VALUE`, nên dùng `long` cho `windowSum`, `currentSum` và kết quả trả về.

- [Brute force](MaxSumBruteForce.java)
- [Sliding window](MaxSumSlidingWindow.java)
- [Template](FixedWindowTemplate.java)

Chạy `maxSumWithTrace(...)` hoặc `fixedWindowWithTrace(...)` để xem phần tử nào đi vào và đi ra khỏi window.
